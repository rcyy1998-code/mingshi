package com.yq.ms.service.contestAndactivity.impl;

import cn.hutool.core.util.IdcardUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.yq.ms.config.MyException;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.contestAndactivity.*;
import com.yq.ms.entity.contestAndactivity.model.BatchApplicationModel;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;
import com.yq.ms.entity.organization.OrganizationPayConfig;
import com.yq.ms.entity.permission.User;
import com.yq.ms.entity.student.Student;
import com.yq.ms.mapper.contestAndactivity.*;
import com.yq.ms.mapper.organization.OrganizationPayConfigMapper;
import com.yq.ms.mapper.student.StudentMapper;
import com.yq.ms.service.contestAndactivity.StudentRegistrationService;
import com.yq.ms.utils.DateTimeUtil;
import com.yq.ms.utils.RandomNumber;
import com.yq.ms.utils.wx.*;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.interceptor.TransactionAspectSupport;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.util.*;

/**
 * <p>
 * 学生报名表 服务实现类
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@Service
public class StudentRegistrationServiceImpl extends ServiceImpl<StudentRegistrationMapper, StudentRegistration> implements StudentRegistrationService {
    @Value("${notify.url}")
    private String url;
    @Resource
    RegistrationCompetitionPointMapper registrationCompetitionPointMapper;
    @Resource
    ContestFormTeamMapper contestFormTeamMapper;
    @Resource
    StudentRegistrationMapper studentRegistrationMapper;
    @Resource
    OrganizationPayConfigMapper organizationPayConfigMapper;
    @Resource
    ContestMapper contestMapper;
    @Resource
    ContestResultMapper contestResultMapper;
    @Resource
    ActivityMapper activityMapper;
    @Resource
    RegistrationGroupMapper registrationGroupMapper;
    @Resource
    AttendanceMapper attendanceMapper;
    @Resource
    AreaContestPalaceMapper areaContestPalaceMapper;
    @Resource
    GroupCategoryMapper groupCategoryMapper;
    @Resource
    StudentMapper studentMapper;
    @Override
    public Map add(StudentRegistration studentRegistration) throws JsonProcessingException {
        List<RegistrationCompetitionPoint> points1 = registrationCompetitionPointMapper.selectList(new QueryWrapper<RegistrationCompetitionPoint>()
                .eq("contest_id", studentRegistration.getContestId())
                .orderByAsc("create_time"));
        if (points1.get(0).getEnable()==0)
            throw new MyException("该赛事已经报名结束！！！");
        User user = UserThreadLocal.get();
        Map<String, Object> map = new HashMap<>();
        studentRegistration.setCreateUserId(user.getId());
        studentRegistration.setExamine(0);
        studentRegistration.setIsBatch(0);
        Contest contest1 = contestMapper.selectById(studentRegistration.getContestId());
        if (contest1.getIsUpload()==0)
            studentRegistration.setIsWorks(0);
        studentRegistration.setIsMustUpdate(contest1.getIsUpload());
        List<SysDic> models = studentRegistration.getModels();
        for (SysDic model : models) {
            if (model.getEntryStr().equals("姓名"))
                studentRegistration.setStuName(model.getParameter());
            if (model.getEntryStr().equals("联系方式"))
                studentRegistration.setPhone(model.getParameter());
            if (model.getEntryStr().equals("登记照"))
                studentRegistration.setImg(model.getParameter());
            if (model.getEntryStr().equals("身份证号"))
                studentRegistration.setIdCard(model.getParameter());
            if (model.getEntryStr().equals("性别"))
                studentRegistration.setSex(model.getParameter());
        }
        List<StudentRegistration> studentRegistrations = studentRegistrationMapper.selectList(new QueryWrapper<StudentRegistration>()
                .eq("id_card", studentRegistration.getIdCard())
                .eq("contest_id", studentRegistration.getContestId()));
        if (!studentRegistrations.isEmpty())
            for (StudentRegistration registration : studentRegistrations) {
                if (registration.getExamine()!=2)
                    throw new MyException("该学员已经报名，请勿重复报名!!!");
            }

        Student id_card = studentMapper.selectOne(new QueryWrapper<Student>().eq("id_card", studentRegistration.getIdCard()));
        studentRegistration.setStuId(id_card.getId());
        List<RegistrationGroup> groups = registrationGroupMapper.selectList(new QueryWrapper<RegistrationGroup>()
                .eq("contest_id", studentRegistration.getContestId()));
        if (groups.size()>0){
            String idCard = studentRegistration.getIdCard();
            Long birth = Long.parseLong(IdcardUtil.getBirth(idCard));
            RegistrationGroup group = registrationGroupMapper.selectById(studentRegistration.getRegistrationGroupId());
            String s = DateTimeUtil.getStrDateTime3(group.getAgeBegin());
            long ageBegin = Long.parseLong(s.replaceAll("-", ""));
            String s1 = DateTimeUtil.getStrDateTime3(group.getAgeOver());
            //String s1 = registrationGroup.getAgeOver().toString();
            long ageOver = Long.parseLong(s1.replaceAll("-", ""));
            if (ageBegin>birth || birth>ageOver)
                throw new MyException("该学员年龄不符合报名年龄标准!!!");
        }

        ObjectMapper objectMapper = new ObjectMapper();
        String str = objectMapper.writeValueAsString(models);
        String replace = str.replace("[", "");
        String replace1 = replace.replace("]", "");
        studentRegistration.setForm(replace1);
        List<RegistrationCompetitionPoint> points = registrationCompetitionPointMapper.selectList(
                new QueryWrapper<RegistrationCompetitionPoint>()
                        .eq("contest_id",studentRegistration.getContestId())
                        .orderByAsc("create_time"));
        studentRegistration.setPointId(points.get(0).getId());

        if (!Objects.isNull(studentRegistration.getIsFee())&&studentRegistration.getIsFee()==1 &&
                !Objects.isNull(studentRegistration.getFeeType())&& studentRegistration.getFeeType()==1)
            studentRegistration.setFeeExamine(0);

        studentRegistrationMapper.insert(studentRegistration);
        if (studentRegistration.getEntryType()==2){
            ContestFormTeam contestFormTeam = new ContestFormTeam();
            contestFormTeam.setIsLeader(1);
            contestFormTeam.setState(0);
            contestFormTeam.setHasCancel(0);
            contestFormTeam.setCreateUserId(user.getId());
            for (SysDic model : models) {
                if (model.getEntryStr().equals("姓名"))
                    contestFormTeam.setUsername(model.getParameter());
                if (model.getEntryStr().equals("联系方式"))
                    contestFormTeam.setMobile(model.getParameter());
                if (model.getEntryStr().equals("登记照"))
                    contestFormTeam.setImg(model.getParameter());
                if (model.getEntryStr().equals("身份证号"))
                    contestFormTeam.setIdCard(model.getParameter());
                if (model.getEntryStr().equals("性别"))
                    contestFormTeam.setSex(model.getParameter());
            }
            long random = RandomNumber.getRandom();
            studentRegistration.setTeamId(random);
            studentRegistration.setIsFormal(0);
            studentRegistrationMapper.updateById(studentRegistration);
            contestFormTeam.setContestFormId(studentRegistration.getId());
            contestFormTeam.setLimitNum(studentRegistration.getMembersNumber()+1);
            contestFormTeam.setStudentId(studentRegistration.getStuId());
            contestFormTeam.setContestId(studentRegistration.getContestId());
            String birth = IdcardUtil.getBirth(studentRegistration.getIdCard());
            contestFormTeam.setBirthday(birth);
            contestFormTeam.setTeamId(random);
            contestFormTeamMapper.insert(contestFormTeam);
        }
//        StudentRegistration registration = studentRegistrationMapper.selectOne(new QueryWrapper<StudentRegistration>()
//                .eq("stu_id", studentRegistration.getStuId())
//                .eq("contest_id", studentRegistration.getContestId()));
        ContestResult contestResult = new ContestResult();
        contestResult.setContestId(studentRegistration.getContestId());
        contestResult.setContestFormId(studentRegistration.getId());
        contestResult.setContestExtendId(points.get(0).getId());
        contestResultMapper.insert(contestResult);
        if (studentRegistration.getIsFee()==1&&studentRegistration.getFeeType()==0) {
            String fee = studentRegistration.getFee().multiply(new BigDecimal(100)).intValue() + "";
            Contest contest = contestMapper.selectById(points.get(0).getContestId());
            String orderNumber= CommonUtil.generateOrderId();//订单号
            try {
                OrganizationPayConfig organizationPayConfig = organizationPayConfigMapper.byOrganizationId(contest.getCreateUserId());
                MyWXPayConfig wxPayConfig = new MyWXPayConfig();
                wxPayConfig.setAppID(organizationPayConfig.getAppId());
                wxPayConfig.setKey(organizationPayConfig.getKeyId());
                wxPayConfig.setMchID(organizationPayConfig.getMchId());
                WXPay wxPay = new WXPay(wxPayConfig);
                Map<String, String> data = new HashMap<>();
                data.put("body", "课程报名付费");
                data.put("out_trade_no", orderNumber);
                String nonceStr = WXPayUtil.generateNonceStr();
                data.put("nonce_str", nonceStr);
                data.put("fee_type", "CNY");
                String format = DateTimeUtil.format(new Date(), "yyyy-MM-dd'T'HH:mm:ssXXX");
//            data.put("time_expire",format);
                data.put("openid", user.getOpenId());
                data.put("total_fee", fee);
                data.put("spbill_create_ip", "127.0.0.1");
                data.put("trade_type", "JSAPI");
                data.put("notify_url", url + "/wx/callback-contest");
                Map<String, String> result = wxPay.unifiedOrder(data);
                if (result != null) {
                    String returnMsg = result.get("return_msg");
                    String returnCode = result.get("return_code");
                    if ("OK".equals(returnMsg) && "SUCCESS".equals(returnCode)) {
                        Map<String, String> resultMap = new HashMap<>();
                        resultMap.put("appId", result.get("appid"));
                        resultMap.put("timeStamp", WXPayUtil.getCurrentTimestamp() + "");
                        resultMap.put("nonceStr", nonceStr);
                        resultMap.put("package", "prepay_id=" + result.get("prepay_id"));
                        SignType signType = SignType.MD5;
                        resultMap.put("signType", signType.name());
                        String signature = null;
                        signature = WXPayUtil.generateSignature(resultMap, wxPayConfig.getKey(), signType);
                        resultMap.put("paySign", signature);
                        resultMap.put("orderId", orderNumber);
                        map.put("payMessage", resultMap);
                        map.put("orderId", studentRegistration.getId());
                        map.put("time", DateTimeUtil.getStrDateTime(new Date()));
                        studentRegistration.setOrderCode(orderNumber);
                        studentRegistrationMapper.updateById(studentRegistration);
                    }
                }
                return map;
            } catch (Exception e) {
                e.printStackTrace();
                throw new MyException("生成微信支付订单失败");
            }
        }
        return map;
    }

    @Override
    public Map entryModel(StudentRegistration studentRegistration) throws JsonProcessingException {
        User user = UserThreadLocal.get();
        Map<String, Object> map = new HashMap<>();
        Activity activity = activityMapper.selectById(studentRegistration.getActivityId());
        studentRegistration.setCreateUserId(user.getId());
        studentRegistration.setExamine(0);
        List<SysDic> models = studentRegistration.getModels();
        ObjectMapper objectMapper = new ObjectMapper();
        String str = objectMapper.writeValueAsString(models);
        String replace = str.replace("[", "");
        String replace1 = replace.replace("]", "");
        studentRegistration.setForm(replace1);
        for (SysDic model : models) {
            if (model.getEntryStr().equals("姓名"))
                studentRegistration.setStuName(model.getParameter());
            if (model.getEntryStr().equals("联系方式"))
                studentRegistration.setPhone(model.getParameter());
            if (model.getEntryStr().equals("登记照"))
                studentRegistration.setImg(model.getParameter());
            if (model.getEntryStr().equals("身份证号"))
                studentRegistration.setIdCard(model.getParameter());
            if (model.getEntryStr().equals("性别"))
                studentRegistration.setSex(model.getParameter());
        }
        StudentRegistration studentRegistration1 = studentRegistrationMapper.selectOne(new QueryWrapper<StudentRegistration>()
                .eq("id_card", studentRegistration.getIdCard())
                .eq("activity_id",studentRegistration.getActivityId()));
        if (!Objects.isNull(studentRegistration1))
            throw new MyException("该学员已经报名，请勿重复报名!!!");

        if (studentRegistration.getIsFee()==1&&studentRegistration.getFeeType()==1)
            studentRegistration.setFeeExamine(0);
        studentRegistrationMapper.insert(studentRegistration);
        if (studentRegistration.getIsFee()==1&&studentRegistration.getFeeType()==0){
            String fee = studentRegistration.getFee().multiply(new BigDecimal(100)).intValue() + "";
            studentRegistration.setFeeExamine(0);
            String orderNumber= CommonUtil.generateOrderId();//订单号
            studentRegistration.setOrderCode(orderNumber);
            try {
                OrganizationPayConfig organizationPayConfig = organizationPayConfigMapper.byOrganizationId(activity.getPositionId());
                MyWXPayConfig wxPayConfig = new MyWXPayConfig();
                wxPayConfig.setAppID(organizationPayConfig.getAppId());
                wxPayConfig.setKey(organizationPayConfig.getKeyId());
                wxPayConfig.setMchID(organizationPayConfig.getMchId());
                WXPay wxPay = new WXPay(wxPayConfig);
                Map<String, String> data = new HashMap<>();
                data.put("body", "活动报名付费");
                data.put("out_trade_no", orderNumber);
                String nonceStr = WXPayUtil.generateNonceStr();
                data.put("nonce_str", nonceStr);
                data.put("fee_type", "CNY");
                String format = DateTimeUtil.format(new Date(), "yyyy-MM-dd'T'HH:mm:ssXXX");
//            data.put("time_expire",format);
                data.put("openid", user.getOpenId());
                data.put("total_fee", fee);
                data.put("spbill_create_ip", "127.0.0.1");
                data.put("trade_type", "JSAPI");
                data.put("notify_url", url + "/wx/callback-activity");
                Map<String, String> result = wxPay.unifiedOrder(data);
                if (result != null) {
                    String returnMsg = result.get("return_msg");
                    String returnCode = result.get("return_code");
                    if ("OK".equals(returnMsg) && "SUCCESS".equals(returnCode)) {
                        Map<String, String> resultMap = new HashMap<>();
                        resultMap.put("appId", result.get("appid"));
                        resultMap.put("timeStamp", WXPayUtil.getCurrentTimestamp() + "");
                        resultMap.put("nonceStr", nonceStr);
                        resultMap.put("package", "prepay_id=" + result.get("prepay_id"));
                        SignType signType = SignType.MD5;
                        resultMap.put("signType", signType.name());
                        String signature = null;
                        signature = WXPayUtil.generateSignature(resultMap, wxPayConfig.getKey(), signType);
                        resultMap.put("paySign", signature);
                        resultMap.put("orderId", orderNumber);
                        map.put("payMessage", resultMap);
                        map.put("orderId", studentRegistration.getId());
                        map.put("time", DateTimeUtil.getStrDateTime(new Date()));
                        studentRegistrationMapper.updateById(studentRegistration);
                    }
                }
                return map;
            } catch (Exception e) {
                e.printStackTrace();
                throw new MyException("生成微信支付订单失败");
            }
        }
        map.put("createTime",DateTimeUtil.getStrDateTime(new Date()));
        return  map;
    }
    //团队预报名
    @Override
    public void teamForecast(StudentRegistration studentRegistration) throws JsonProcessingException {
        User user = UserThreadLocal.get();
        studentRegistration.setCreateUserId(user.getId());
        //studentRegistration.setExamine(0);
        studentRegistration.setIsWorks(0);
        studentRegistration.setIsBatch(0);

        List<SysDic> models = studentRegistration.getModels();
        for (SysDic model : models) {
            if (model.getEntryStr().equals("姓名"))
                studentRegistration.setStuName(model.getParameter());
            if (model.getEntryStr().equals("联系方式"))
                studentRegistration.setPhone(model.getParameter());
            if (model.getEntryStr().equals("登记照"))
                studentRegistration.setImg(model.getParameter());
            if (model.getEntryStr().equals("身份证号"))
                studentRegistration.setIdCard(model.getParameter());
        }
        List<RegistrationGroup> groups = registrationGroupMapper.selectList(new QueryWrapper<RegistrationGroup>()
                .eq("contest_id", studentRegistration.getContestId()));
        if (groups.size()>0){
            String idCard = studentRegistration.getIdCard();
            Long birth = Long.parseLong(IdcardUtil.getBirth(idCard));
            RegistrationGroup group = registrationGroupMapper.selectById(studentRegistration.getRegistrationGroupId());
            String s = DateTimeUtil.getStrDateTime3(group.getAgeBegin());
            long ageBegin = Long.parseLong(s.replaceAll("-", ""));
            String s1 = DateTimeUtil.getStrDateTime3(group.getAgeOver());
            //String s1 = registrationGroup.getAgeOver().toString();
            long ageOver = Long.parseLong(s1.replaceAll("-", ""));
            if (ageBegin>birth || birth>ageOver)
                throw new MyException("该学员年龄不符合报名年龄标准!!!");
        }

        ObjectMapper objectMapper = new ObjectMapper();
        String str = objectMapper.writeValueAsString(models);
        String replace = str.replace("[", "");
        String replace1 = replace.replace("]", "");
        studentRegistration.setForm(replace1);
        List<RegistrationCompetitionPoint> points = registrationCompetitionPointMapper.selectList(
                new QueryWrapper<RegistrationCompetitionPoint>()
                        .eq("contest_id",studentRegistration.getContestId())
                        .orderByAsc("create_time"));
        studentRegistration.setPointId(points.get(0).getId());
        studentRegistrationMapper.insert(studentRegistration);
        ContestFormTeam contestFormTeam = contestFormTeamMapper.selectOne(new QueryWrapper<ContestFormTeam>()
                .eq("contest_id", studentRegistration.getContestId())
                .eq("student_id", studentRegistration.getStuId()));
        contestFormTeam.setContestFormId(studentRegistration.getId());
        contestFormTeamMapper.updateById(contestFormTeam);
        if (studentRegistration.getTeams().size()>0){
            for (ContestFormTeam team : studentRegistration.getTeams()) {
                team.setTeamId(contestFormTeam.getTeamId());
                team.setIsLeader(2);
                team.setContestId(contestFormTeam.getContestId());
                team.setContestFormId(studentRegistration.getId());
                String birth = IdcardUtil.getBirth(team.getIdCard());
                team.setBirthday(birth);
                contestFormTeamMapper.insert(team);
            }

        }

    }
    //团队正式报名
    @Override
    public void teamOfficialRegistration(StudentRegistration studentRegistration) throws JsonProcessingException {
        studentRegistration.setIsFormal(1);
        studentRegistrationMapper.updateById(studentRegistration);

//        User user = UserThreadLocal.get();
//        Map<String, Object> map = new HashMap<>();
//        StudentRegistration registration = studentRegistrationMapper.selectById(studentRegistration.getId());
//        studentRegistration.setExamine(0);
//        List<RegistrationCompetitionPoint> points = registrationCompetitionPointMapper.selectList(
//                new QueryWrapper<RegistrationCompetitionPoint>()
//                        .eq("contest_id",studentRegistration.getContestId())
//                        .orderByAsc("create_time"));
//        studentRegistration.setPointId(points.get(0).getId());
//        if (studentRegistration.getIsFee()==1&&studentRegistration.getFeeType()==1)
//            studentRegistration.setFeeExamine(0);
//        studentRegistrationMapper.updateById(studentRegistration);
//        if (studentRegistration.getIsFee()==1&&studentRegistration.getFeeType()==0) {
//            String fee = studentRegistration.getFee().multiply(new BigDecimal(100)).intValue() + "";
//            Contest contest = contestMapper.selectById(points.get(0).getContestId());
//            String orderNumber= CommonUtil.generateOrderId();//订单号
//            try {
//                OrganizationPayConfig organizationPayConfig = organizationPayConfigMapper.byOrganizationId(contest.getCreateUserId());
//                MyWXPayConfig wxPayConfig = new MyWXPayConfig();
//                wxPayConfig.setAppID(organizationPayConfig.getAppId());
//                wxPayConfig.setKey(organizationPayConfig.getKeyId());
//                wxPayConfig.setMchID(organizationPayConfig.getMchId());
//                WXPay wxPay = new WXPay(wxPayConfig);
//                Map<String, String> data = new HashMap<>();
//                data.put("body", "课程报名付费");
//                data.put("out_trade_no", orderNumber);
//                String nonceStr = WXPayUtil.generateNonceStr();
//                data.put("nonce_str", nonceStr);
//                data.put("fee_type", "CNY");
//                String format = DateTimeUtil.format(new Date(), "yyyy-MM-dd'T'HH:mm:ssXXX");
////            data.put("time_expire",format);
//                data.put("openid", user.getOpenId());
//                data.put("total_fee", fee);
//                data.put("spbill_create_ip", "127.0.0.1");
//                data.put("trade_type", "JSAPI");
//                data.put("notify_url", url + "/wx/callback-contest");
//                Map<String, String> result = wxPay.unifiedOrder(data);
//                if (result != null) {
//                    String returnMsg = result.get("return_msg");
//                    String returnCode = result.get("return_code");
//                    if ("OK".equals(returnMsg) && "SUCCESS".equals(returnCode)) {
//                        Map<String, String> resultMap = new HashMap<>();
//                        resultMap.put("appId", result.get("appid"));
//                        resultMap.put("timeStamp", WXPayUtil.getCurrentTimestamp() + "");
//                        resultMap.put("nonceStr", nonceStr);
//                        resultMap.put("package", "prepay_id=" + result.get("prepay_id"));
//                        SignType signType = SignType.MD5;
//                        resultMap.put("signType", signType.name());
//                        String signature = null;
//                        signature = WXPayUtil.generateSignature(resultMap, wxPayConfig.getKey(), signType);
//                        resultMap.put("paySign", signature);
//                        resultMap.put("orderId", orderNumber);
//                        map.put("payMessage", resultMap);
//                        map.put("orderId", studentRegistration.getId());
//                        map.put("time", DateTimeUtil.getStrDateTime(new Date()));
//                        studentRegistration.setOrderCode(orderNumber);
//                        studentRegistrationMapper.updateById(studentRegistration);
//                    }
//                }
//                return map;
//            } catch (Exception e) {
//                e.printStackTrace();
//                throw new MyException("生成微信支付订单失败");
//            }
//        }
//        return map;
    }

    @Override
    public StudentRegistration contestRegistrationDetail(Long id) {
        StudentRegistration registration = studentRegistrationMapper.selectById(id);
        Contest contest = contestMapper.selectById(registration.getContestId());
        if (!Objects.isNull(contest.getWorkLimit()))
            registration.setWorkLimit(contest.getWorkLimit());
        if (!Objects.isNull(contest.getWorks())){
            if (contest.getWorks()==0)
                registration.setOneOrMore(1);
            if (contest.getWorks()==1)
                registration.setOneOrMore(2);
        }
        if (contest.getIsUpload()==1)
            registration.setOneOrMore(0);

        String str =  "["+registration.getForm()+"]";
        List<SysDic> sysDics = JSONObject.parseArray(str, SysDic.class);
        registration.setModels(sysDics);
        if (registration.getEntryType()==2){
            List<ContestFormTeam> contestFormTeams = contestFormTeamMapper.selectList(new QueryWrapper<ContestFormTeam>()
                    .eq("team_id", registration.getTeamId()));
            registration.setTeams(contestFormTeams);
        }
        RegistrationGroup registrationGroup = registrationGroupMapper.selectById(registration.getRegistrationGroupId());
        registration.setRegistrationGroupName(registrationGroup.getGroupName());
        AreaContestPalace areaContestPalace = areaContestPalaceMapper.selectById(registration.getZoneId());
        registration.setZoneName(areaContestPalace.getEntryAreaName());
        if (!Objects.isNull(registration.getRegistrationGroupTypeId())){
            GroupCategory groupCategory = groupCategoryMapper.selectById(registration.getRegistrationGroupTypeId());
            registration.setGroupCateName(groupCategory.getCategoryName());
        }
        return registration;

    }

    @Override
    public StudentRegistration activityRegistrationDetail(Long contestFormId) {
        StudentRegistration registration = studentRegistrationMapper.selectById(contestFormId);
        Attendance attendance = attendanceMapper.selectOne(new QueryWrapper<Attendance>()
                .eq("content_form_id", registration.getId())
                .eq("activity_id", registration.getActivityId())
        );
        if (!Objects.isNull(attendance))
            registration.setIsAttendance(attendance.getIsAttendance());
        String str =  "["+registration.getForm()+"]";
        List<SysDic> sysDics = JSONObject.parseArray(str, SysDic.class);
        registration.setModels(sysDics);
        return registration;
    }

    @Override
    public void updateOnce(StudentRegistration studentRegistration) throws JsonProcessingException {
        //User user = UserThreadLocal.get();
        StudentRegistration registration = studentRegistrationMapper.selectById(studentRegistration);
        Contest contest = contestMapper.selectById(registration.getContestId());
        if (registration.getEntryType()==2&&!Objects.isNull(studentRegistration.getTeams())&&!studentRegistration.getTeams().isEmpty()) {
            for (ContestFormTeam team : studentRegistration.getTeams()) {
                contestFormTeamMapper.updateById(team);
            }
        }
        //studentRegistration.setCreateUserId(user.getId());

        attendanceMapper.delete(new QueryWrapper<Attendance>()
                .eq("content_form_id", studentRegistration.getId()));
        studentRegistration.setExamine(0);
        //studentRegistration.setIsWorks(0);
        if (contest.getIsUpload()==0)
            studentRegistration.setWorksExamine(0);
        List<SysDic> models = studentRegistration.getModels();
        ObjectMapper objectMapper = new ObjectMapper();
        String str = objectMapper.writeValueAsString(models);
        String replace = str.replace("[", "");
        String replace1 = replace.replace("]", "");
        studentRegistration.setForm(replace1);
        studentRegistrationMapper.updateById(studentRegistration);

        List<RegistrationCompetitionPoint> points = registrationCompetitionPointMapper.selectList(
                new QueryWrapper<RegistrationCompetitionPoint>()
                        .eq("contest_id",registration.getContestId())
                        .orderByAsc("create_time"));
        List<ContestResult> contestResults = contestResultMapper.selectList(new QueryWrapper<ContestResult>()
                .eq("contest_form_id", registration.getId())
                .eq("contest_id", registration.getContestId()));
        for (ContestResult contestResult : contestResults) {
            if (!contestResult.getContestExtendId().equals(points.get(0).getId())){
                contestResultMapper.deleteById(contestResult);
            }
        }
    }

    @Override
    public void updateOnceActivity(StudentRegistration studentRegistration) throws JsonProcessingException {
        User user = UserThreadLocal.get();
        studentRegistration.setCreateUserId(user.getId());
        studentRegistration.setExamine(0);
        List<SysDic> models = studentRegistration.getModels();
        ObjectMapper objectMapper = new ObjectMapper();
        String str = objectMapper.writeValueAsString(models);
        String replace = str.replace("[", "");
        String replace1 = replace.replace("]", "");
        studentRegistration.setForm(replace1);
        studentRegistrationMapper.updateById(studentRegistration);
    }

    @Override
    public Map getIt(StudentRegistration one) {
        User user = UserThreadLocal.get();
        Map<String, Object> map = new HashMap<>();
        StudentRegistration studentRegistration = studentRegistrationMapper.selectById(one.getContestFormId());
        String orderNumber= CommonUtil.generateOrderId();//订单号
        String fee = studentRegistration.getFee().multiply(new BigDecimal(100)).intValue() + "";
        studentRegistration.setOrderCode(orderNumber);
        Contest contest = contestMapper.selectById(studentRegistration.getContestId());
        try {
            OrganizationPayConfig organizationPayConfig = organizationPayConfigMapper.byOrganizationId(contest.getCreateUserId());
            MyWXPayConfig wxPayConfig = new MyWXPayConfig();
            wxPayConfig.setAppID(organizationPayConfig.getAppId());
            wxPayConfig.setKey(organizationPayConfig.getKeyId());
            wxPayConfig.setMchID(organizationPayConfig.getMchId());
            WXPay wxPay = new WXPay(wxPayConfig);
            Map<String, String> data = new HashMap<>();
            data.put("body", "课程报名付费");
            data.put("out_trade_no", orderNumber);
            String nonceStr = WXPayUtil.generateNonceStr();
            data.put("nonce_str", nonceStr);
            data.put("fee_type", "CNY");
            String format = DateTimeUtil.format(new Date(), "yyyy-MM-dd'T'HH:mm:ssXXX");
//            data.put("time_expire",format);
            data.put("openid", user.getOpenId());
            data.put("total_fee", fee);
            data.put("spbill_create_ip", "127.0.0.1");
            data.put("trade_type", "JSAPI");
            data.put("notify_url", url + "/wx/callback-contest");
            Map<String, String> result = wxPay.unifiedOrder(data);
            if (result != null) {
                String returnMsg = result.get("return_msg");
                String returnCode = result.get("return_code");
                if ("OK".equals(returnMsg) && "SUCCESS".equals(returnCode)) {
                    Map<String, String> resultMap = new HashMap<>();
                    resultMap.put("appId", result.get("appid"));
                    resultMap.put("timeStamp", WXPayUtil.getCurrentTimestamp() + "");
                    resultMap.put("nonceStr", nonceStr);
                    resultMap.put("package", "prepay_id=" + result.get("prepay_id"));
                    SignType signType = SignType.MD5;
                    resultMap.put("signType", signType.name());
                    String signature = null;
                    signature = WXPayUtil.generateSignature(resultMap, wxPayConfig.getKey(), signType);
                    resultMap.put("paySign", signature);
                    resultMap.put("orderId", orderNumber);
                    map.put("payMessage", resultMap);
                    map.put("orderId", studentRegistration.getId());
                    map.put("time", DateTimeUtil.getStrDateTime(new Date()));
                    studentRegistration.setOrderCode(orderNumber);
                    studentRegistrationMapper.updateById(studentRegistration);
                }
            }
            return map;
        } catch (Exception e) {
            e.printStackTrace();
            throw new MyException("生成微信支付订单失败");
        }
    }

    @Override
    public Map activityGetIt(StudentRegistration one) {
        User user = UserThreadLocal.get();
        StudentRegistration studentRegistration = studentRegistrationMapper.selectById(one.getContestFormId());
        String orderNumber= CommonUtil.generateOrderId();//订单号
        String fee = studentRegistration.getFee().multiply(new BigDecimal(100)).intValue() + "";
        Activity activity = activityMapper.selectById(studentRegistration.getActivityId());
        studentRegistration.setOrderCode(orderNumber);
        Map<String, Object> map = new HashMap<>();
        try {
            OrganizationPayConfig organizationPayConfig = organizationPayConfigMapper.byOrganizationId(activity.getPositionId());
            MyWXPayConfig wxPayConfig = new MyWXPayConfig();
            wxPayConfig.setAppID(organizationPayConfig.getAppId());
            wxPayConfig.setKey(organizationPayConfig.getKeyId());
            wxPayConfig.setMchID(organizationPayConfig.getMchId());
            WXPay wxPay = new WXPay(wxPayConfig);
            Map<String, String> data = new HashMap<>();
            data.put("body", "活动报名付费");
            data.put("out_trade_no", orderNumber);
            String nonceStr = WXPayUtil.generateNonceStr();
            data.put("nonce_str", nonceStr);
            data.put("fee_type", "CNY");
            String format = DateTimeUtil.format(new Date(), "yyyy-MM-dd'T'HH:mm:ssXXX");
//            data.put("time_expire",format);
            data.put("openid", user.getOpenId());
            data.put("total_fee", fee);
            data.put("spbill_create_ip", "127.0.0.1");
            data.put("trade_type", "JSAPI");
            data.put("notify_url", url + "/wx/callback-activity");
            Map<String, String> result = wxPay.unifiedOrder(data);
            if (result != null) {
                String returnMsg = result.get("return_msg");
                String returnCode = result.get("return_code");
                if ("OK".equals(returnMsg) && "SUCCESS".equals(returnCode)) {
                    Map<String, String> resultMap = new HashMap<>();
                    resultMap.put("appId", result.get("appid"));
                    resultMap.put("timeStamp", WXPayUtil.getCurrentTimestamp() + "");
                    resultMap.put("nonceStr", nonceStr);
                    resultMap.put("package", "prepay_id=" + result.get("prepay_id"));
                    SignType signType = SignType.MD5;
                    resultMap.put("signType", signType.name());
                    String signature = null;
                    signature = WXPayUtil.generateSignature(resultMap, wxPayConfig.getKey(), signType);
                    resultMap.put("paySign", signature);
                    resultMap.put("orderId", orderNumber);
                    map.put("payMessage", resultMap);
                    map.put("orderId", studentRegistration.getId());
                    map.put("time", DateTimeUtil.getStrDateTime(new Date()));
                    studentRegistrationMapper.updateById(studentRegistration);
                }
            }
            return map;
        } catch (Exception e) {
            e.printStackTrace();
            throw new MyException("生成微信支付订单失败");
        }

    }

}
