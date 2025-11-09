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
import com.yq.ms.entity.organization.Organization;
import com.yq.ms.entity.organization.OrganizationPayConfig;
import com.yq.ms.entity.permission.User;
import com.yq.ms.entity.student.Student;
import com.yq.ms.entity.teacher.TeacherInformation;
import com.yq.ms.mapper.contestAndactivity.*;
import com.yq.ms.mapper.organization.OrganizationMapper;
import com.yq.ms.mapper.organization.OrganizationPayConfigMapper;
import com.yq.ms.mapper.student.StudentMapper;
import com.yq.ms.mapper.teacher.TeacherInformationMapper;
import com.yq.ms.service.contestAndactivity.StudentRegistrationService;
import com.yq.ms.utils.DateTimeUtil;
import com.yq.ms.utils.RandomNumber;
import com.yq.ms.utils.wx.*;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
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
@Transactional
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
    @Resource
    TeacherInformationMapper teacherInformationMapper;
    @Resource
    OrganizationMapper organizationMapper;
    @Resource
    BatchRegistrationMessageMapper batchRegistrationMessageMapper;
    @Resource
    BatchTeacherMapper batchTeacherMapper;

    @Override
    public Map addExcelToOne(MultipartFile file, HttpServletRequest request){
        String name =  request.getParameter("name");
        User user = UserThreadLocal.get();
        TeacherInformation phone = teacherInformationMapper.selectOne(new QueryWrapper<TeacherInformation>()
                .eq("phone", user.getPhone()).eq("type",1));
        Organization organization = organizationMapper.selectById(phone.getOrganizationId());
        BatchTeacher batchTeacher = new BatchTeacher();
        batchTeacher.setTeacherName(phone.getName());
        batchTeacher.setIsExcel(0);
        batchTeacher.setEntryType(1);
        batchTeacher.setPositionId(phone.getOrganizationId());
        batchTeacher.setTeacherId(user.getId());
        batchTeacher.setPhone(phone.getPhone());
        batchTeacher.setPositionName(organization.getName());
        batchTeacher.setFilename(name);
        batchTeacherMapper.insert(batchTeacher);
        InputStream fileInputStream= null;
        try {
            fileInputStream= file.getInputStream();
            Workbook workbook=new XSSFWorkbook(fileInputStream);
            Sheet sheet = workbook.getSheetAt(0); // 获取第一个Sheet页
            for (int i = 1;i<1000;i++) {
                BatchApplicationModel model = new BatchApplicationModel();
                BatchRegistrationMessage batchRegistrationMessage = new BatchRegistrationMessage();
                Row row = sheet.getRow(i);
                if (row == null) {
                    break;
                }
                Cell c0 = row.getCell(0);
                if (c0 == null) {
                    break;
                }
                String s0 = c0.getStringCellValue();
                if (s0 == null || s0.equals("")) {
                    break;
                }
                model.setName(s0);
                Contest contest = contestMapper.selectOne(new QueryWrapper<Contest>()
                        .eq("contest_name", s0));
                batchRegistrationMessage.setContestId(contest.getId());
                Cell c1 = row.getCell(1);
                String s1 = null;
                String s2 = null;
                String s3 = null;
                String s4 = null;
                String s5 = null;
                if (c1.getCellType() == CellType.NUMERIC)
                    s1 = String.valueOf(c1.getNumericCellValue());
                    // 处理数字值
                else if (c1.getCellType() == CellType.STRING)
                    s1 = c1.getStringCellValue();
                // 处理字符串
                model.setIdCord(s1);
                batchRegistrationMessage.setName(s1);
                Cell c2 = row.getCell(2);
                if (c2.getCellType() == CellType.NUMERIC)
                    s2 = String.valueOf(c2.getNumericCellValue());
                    // 处理数字值
                else if (c2.getCellType() == CellType.STRING)
                    s2 = c2.getStringCellValue();
                model.setPhone(s2);
                batchRegistrationMessage.setPhone(s2);
                Cell c3 = row.getCell(3);
                if (c3.getCellType() == CellType.NUMERIC)
                    s3 = String.valueOf(c3.getNumericCellValue());
                    // 处理数字值
                else if (c3.getCellType() == CellType.STRING)
                    s3 = c3.getStringCellValue();
                batchRegistrationMessage.setIdCard(s3);
                model.setArea(s3);
                Cell c4 = row.getCell(4);
                if (c4.getCellType() == CellType.NUMERIC)
                    s4 = String.valueOf(c4.getNumericCellValue());
                    // 处理数字值
                else if (c4.getCellType() == CellType.STRING)
                    s4 = c4.getStringCellValue();
                batchRegistrationMessage.setWorkType(s4);
                Cell c5 = row.getCell(5);
                if (c5.getCellType() == CellType.NUMERIC)
                    s5 = String.valueOf(c5.getNumericCellValue());
                    // 处理数字值
                else if (c5.getCellType() == CellType.STRING)
                    s5 = c5.getStringCellValue();
                batchRegistrationMessage.setWorkContent(s5);
                batchRegistrationMessage.setEntryType(1);
                batchRegistrationMessage.setBatchTeacherId(batchTeacher.getId());
                List<BatchRegistrationMessage> list = batchRegistrationMessageMapper.selectList(new QueryWrapper<BatchRegistrationMessage>()
                        .eq("id_card", batchRegistrationMessage.getIdCard())
                        .eq("contest_id", batchRegistrationMessage.getContestId()));
                if (!list.isEmpty())
                    throw new MyException("该学员已经在该赛事，请勿重复上传!!!");
                batchRegistrationMessageMapper.insert(batchRegistrationMessage);
            }
            List<BatchRegistrationMessage> list = batchRegistrationMessageMapper.selectList(new QueryWrapper<BatchRegistrationMessage>()
                    .eq("batch_teacher_id", batchTeacher.getId()));
            Contest contest = contestMapper.selectById(list.get(0).getContestId());
            batchTeacher.setContestName(contest.getContestName());
            batchTeacherMapper.updateById(batchTeacher);
            return null;
        } catch (IOException e) {
            e.printStackTrace();
        }
        throw  new MyException("导入失败！！！");
    }

    @Override
    public Map excelToTeam(MultipartFile file, HttpServletRequest request) throws IOException {
        String name =  request.getParameter("name");
        User user = UserThreadLocal.get();
        TeacherInformation phone = teacherInformationMapper.selectOne(new QueryWrapper<TeacherInformation>()
                .eq("phone", user.getPhone()).eq("type",1));
        Organization organization = organizationMapper.selectById(phone.getOrganizationId());
        BatchTeacher batchTeacher = new BatchTeacher();
        batchTeacher.setTeacherName(phone.getName());
        batchTeacher.setIsExcel(0);
        batchTeacher.setEntryType(2);
        batchTeacher.setPositionId(phone.getOrganizationId());
        batchTeacher.setTeacherId(user.getId());
        batchTeacher.setFilename(name);
        batchTeacher.setPhone(phone.getPhone());
        batchTeacher.setPositionName(organization.getName());
        batchTeacherMapper.insert(batchTeacher);
        InputStream fileInputStream= null;
        try {
            fileInputStream= file.getInputStream();
            Workbook workbook=new XSSFWorkbook(fileInputStream);
            Sheet sheet = workbook.getSheetAt(0); // 获取第一个Sheet页
            for (int i = 1;i<1000;i++) {
                BatchApplicationModel model = new BatchApplicationModel();
                BatchRegistrationMessage batchRegistrationMessage = new BatchRegistrationMessage();
                Row row = sheet.getRow(i);
                if (row == null) {
                    break;
                }
                Cell c0 = row.getCell(0);
                if (c0 == null) {
                    break;
                }
                String s0 = c0.getStringCellValue();
                if (s0 == null || s0.equals("")) {
                    break;
                }
                model.setName(s0);
                Contest contest = contestMapper.selectOne(new QueryWrapper<Contest>()
                        .eq("contest_name", s0));
                batchRegistrationMessage.setContestId(contest.getId());
                Cell c1 = row.getCell(1);
                String s1 = null;
                String s2 = null;
                String s3 = null;
                String s4 = null;
                String s5 = null;
                String s6 = null;
                String s7 = null;
                if (c1.getCellType() == CellType.NUMERIC)
                    s1 = String.valueOf(c1.getNumericCellValue());
                    // 处理数字值
                else if (c1.getCellType() == CellType.STRING)
                    s1 = c1.getStringCellValue();
                // 处理字符串
                model.setIdCord(s1);
                batchRegistrationMessage.setName(s1);
                Cell c2 = row.getCell(2);
                if (c2.getCellType() == CellType.NUMERIC)
                    s2 = String.valueOf(c2.getNumericCellValue());
                    // 处理数字值
                else if (c2.getCellType() == CellType.STRING)
                    s2 = c2.getStringCellValue();
                model.setPhone(s2);
                batchRegistrationMessage.setPhone(s2);
                Cell c3 = row.getCell(3);
                if (c3.getCellType() == CellType.NUMERIC)
                    s3 = String.valueOf(c3.getNumericCellValue());
                    // 处理数字值
                else if (c3.getCellType() == CellType.STRING)
                    s3 = c3.getStringCellValue();
                batchRegistrationMessage.setIdCard(s3);
                model.setArea(s3);
                Cell c4 = row.getCell(4);
                if (c4.getCellType() == CellType.NUMERIC)
                    s4 = String.valueOf(c4.getNumericCellValue());
                    // 处理数字值
                else if (c4.getCellType() == CellType.STRING)
                    s4 = c4.getStringCellValue();
                batchRegistrationMessage.setWorkType(s4);
                Cell c5 = row.getCell(5);
                if (c5.getCellType() == CellType.NUMERIC)
                    s5 = String.valueOf(c5.getNumericCellValue());
                    // 处理数字值
                else if (c5.getCellType() == CellType.STRING)
                    s5 = c5.getStringCellValue();
                batchRegistrationMessage.setWorkContent(s5);
                Cell c6 = row.getCell(6);
                if (c6.getCellType() == CellType.NUMERIC)
                    s6 = String.valueOf(c6.getNumericCellValue());
                    // 处理数字值
                else if (c6.getCellType() == CellType.STRING)
                    s6 = c6.getStringCellValue();
                if (s6.equals("团长"))
                    batchRegistrationMessage.setIsLeader(1);
                else
                    batchRegistrationMessage.setIsLeader(2);
                Cell c7 = row.getCell(7);
                if (c7.getCellType() == CellType.NUMERIC)
                    s7 = String.valueOf(c7.getNumericCellValue());
                    // 处理数字值
                else if (c7.getCellType() == CellType.STRING)
                    s7 = c7.getStringCellValue();
                batchRegistrationMessage.setTeamName(s7);
                batchRegistrationMessage.setEntryType(2);
                batchRegistrationMessage.setBatchTeacherId(batchTeacher.getId());
                List<BatchRegistrationMessage> list = batchRegistrationMessageMapper.selectList(new QueryWrapper<BatchRegistrationMessage>()
                        .eq("id_card", batchRegistrationMessage.getIdCard())
                        .eq("contest_id", batchRegistrationMessage.getContestId()));
                if (!list.isEmpty())
                    throw new MyException("该学员已经在该赛事，请勿重复上传!!!");
                batchRegistrationMessageMapper.insert(batchRegistrationMessage);
            }
            List<BatchRegistrationMessage> list = batchRegistrationMessageMapper.selectList(new QueryWrapper<BatchRegistrationMessage>()
                    .eq("batch_teacher_id", batchTeacher.getId()));
            Contest contest = contestMapper.selectById(list.get(0).getContestId());
            batchTeacher.setContestName(contest.getContestName());
            batchTeacherMapper.updateById(batchTeacher);
            return null;
        } catch (IOException e) {
            e.printStackTrace();
        }
        throw  new MyException("导入失败！！！");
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
    public void teamOfficialRegistration(StudentRegistration studentRegistration) {
        studentRegistration.setIsFormal(1);
        studentRegistrationMapper.updateById(studentRegistration);

    }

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


}
