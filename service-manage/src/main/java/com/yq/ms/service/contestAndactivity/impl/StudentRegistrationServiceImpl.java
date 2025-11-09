package com.yq.ms.service.contestAndactivity.impl;
import cn.hutool.core.util.IdcardUtil;
import cn.hutool.core.util.ZipUtil;
import com.alibaba.fastjson.JSONArray;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.yq.ms.config.MyException;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.contestAndactivity.*;
import com.yq.ms.entity.contestAndactivity.model.BatchApplicationModel;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;
import com.yq.ms.entity.organization.OrganizationPayConfig;
import com.yq.ms.entity.permission.User;
import com.yq.ms.entity.permission.vo.UserVo;
import com.yq.ms.entity.student.Student;
import com.yq.ms.mapper.contestAndactivity.*;
import com.yq.ms.mapper.organization.OrganizationPayConfigMapper;
import com.yq.ms.mapper.student.StudentMapper;
import com.yq.ms.service.contestAndactivity.AttendanceInstallService;
import com.yq.ms.service.contestAndactivity.ContestResultService;
import com.yq.ms.service.contestAndactivity.MessageService;
import com.yq.ms.service.contestAndactivity.StudentRegistrationService;
import com.yq.ms.utils.DateTimeUtil;
import com.yq.ms.utils.RandomNumber;
import com.yq.ms.utils.ZipFileUtils;
import com.yq.ms.utils.wx.*;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;
import org.springframework.web.multipart.MultipartFile;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.io.*;
import java.math.BigDecimal;
import java.net.URL;
import java.net.URLEncoder;
import java.util.*;
import java.util.stream.Collectors;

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
    @Resource
    ContestMapper contestMapper;
    @Resource
    EnrtyCompetitionModelMapper enrtyCompetitionModelMapper;
    @Resource
    StudentRegistrationMapper studentRegistrationMapper;
    @Resource
    OrganizationPayConfigMapper organizationPayConfigMapper;
    @Resource
    RegistrationCompetitionPointMapper registrationCompetitionPointMapper;
    @Resource
    ContestFormTeamMapper contestFormTeamMapper;
    @Resource
    ContestResultMapper contestResultMapper;
    @Value("${notify.url}")
    private String url;
    @Resource
    ActivityMapper activityMapper;
    @Resource
    RegistrationGroupMapper registrationGroupMapper;
    @Resource
    StudentMapper studentMapper;
    @Resource
    AttendanceInstallMapper attendanceInstallMapper;
    @Resource
    AttendanceMapper attendanceMapper;
    @Resource
    BatchRegistrationMessageMapper batchRegistrationMessageMapper;

    @Resource
    MessageMapper messageMapper;
    @Resource
    MessageConfirmMapper messageConfirmMapper;
    @Resource
    BatchTeacherMapper batchTeacherMapper;
    @Override
    public Map addExcels(MultipartFile file, EventDynamicsModel eventDynamicsModel){
        ArrayList<BatchApplicationModel> models = new ArrayList<>();
        InputStream fileInputStream= null;
        try {
            fileInputStream= file.getInputStream();
            Workbook workbook=new XSSFWorkbook(fileInputStream);
            Sheet sheet = workbook.getSheetAt(0); // 获取第一个Sheet页
            for (int i = 1;i<1000;i++) {
                BatchApplicationModel model = new BatchApplicationModel();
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
                Cell c1 = row.getCell(1);
                String s1 = null;
                String s2 = null;
                if (c1.getCellType() == CellType.NUMERIC)
                    s1 = String.valueOf(c1.getNumericCellValue());
                    // 处理数字值
                else if (c1.getCellType() == CellType.STRING)
                    s1 = c1.getStringCellValue();
                // 处理字符串
                model.setIdCord(s1);

                Cell c2 = row.getCell(2);
                if (c2.getCellType() == CellType.NUMERIC)
                    s2 = String.valueOf(c2.getNumericCellValue());
                    // 处理数字值
                 else if (c2.getCellType() == CellType.STRING)
                    s2 = c2.getStringCellValue();
                 model.setPhone(s2);

                 Cell c3 = row.getCell(3);
                 String s3 = c3.getStringCellValue();
                 model.setArea(s3);
                 models.add(model);
            }

            Contest contest = contestMapper.selectById(eventDynamicsModel.getContestId());
            EnrtyCompetitionModel enrtyCompetitionModel = enrtyCompetitionModelMapper.selectById(contest.getContestEnrollId());
            String str =  "["+enrtyCompetitionModel.getForm()+"]";
            List<SysDic> sysDics = (List<SysDic>) JSONArray.parse(str);
            enrtyCompetitionModel.setModels(sysDics);
            Map<Object, Object> map = new HashMap<>();
            map.put("userParameters",models);
            map.put("enrty",enrtyCompetitionModel);
            return map;
        } catch (IOException e) {
            e.printStackTrace();
        }
        throw  new MyException("导入失败！！！");
    }



    @Override
    public Map addExcel(MultipartFile file){
        ArrayList<BatchApplicationModel> models = new ArrayList<>();
        InputStream fileInputStream= null;
        try {
            fileInputStream= file.getInputStream();
            Workbook workbook=new XSSFWorkbook(fileInputStream);
            Sheet sheet = workbook.getSheetAt(0); // 获取第一个Sheet页
            for (int i = 1;i<1000;i++) {
                BatchApplicationModel model = new BatchApplicationModel();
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
                Cell c1 = row.getCell(1);
                String s1 = null;
                String s2 = null;
                if (c1.getCellType() == CellType.NUMERIC)
                    s1 = String.valueOf(c1.getNumericCellValue());
                    // 处理数字值
                else if (c1.getCellType() == CellType.STRING)
                    s1 = c1.getStringCellValue();
                // 处理字符串
                model.setIdCord(s1);

                Cell c2 = row.getCell(2);
                if (c2.getCellType() == CellType.NUMERIC)
                    s2 = String.valueOf(c2.getNumericCellValue());
                    // 处理数字值
                else if (c2.getCellType() == CellType.STRING)
                    s2 = c2.getStringCellValue();
                model.setPhone(s2);

                Cell c3 = row.getCell(3);
                String s3 = c3.getStringCellValue();
                model.setArea(s3);
                models.add(model);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
        throw  new MyException("导入失败！！！");
    }

    @Override
    public StudentRegistration detailToRegistration(Long id) {
        StudentRegistration registration = studentRegistrationMapper.selectById(id);
        String str = "["+registration.getForm()+"]";
        List<SysDic> sysDics = (List<SysDic>) JSONArray.parse(str);
        registration.setModels(sysDics);
        return registration;
    }

    @Override
    public boolean refund(StudentRegistration studentRegistration) {
        User user = UserThreadLocal.get();
        if (studentRegistration.getFeeExamine()==4){
            studentRegistration.setRefundDate(new Date());
            studentRegistration.setRefundPerson(user.getNickname());
            studentRegistration.setRefundPersonId(user.getId());
            studentRegistrationMapper.updateById(studentRegistration);
            return true;
        }
        if (studentRegistration.getFeeExamine()==5){
            studentRegistration.setRefundDate(new Date());
            studentRegistration.setRefundPerson(user.getNickname());
            studentRegistration.setRefundPersonId(user.getId());
            studentRegistration.setExamine(2);
            studentRegistrationMapper.updateById(studentRegistration);
            StudentRegistration registration = studentRegistrationMapper.selectById(studentRegistration);
            if (registration.getEntryType()==2&&!Objects.isNull(registration.getTeamId())){
                contestFormTeamMapper.delete(new QueryWrapper<ContestFormTeam>()
                        .eq("team_id",registration.getTeamId()));
            }
            return true;
        }

        StudentRegistration registration = studentRegistrationMapper.selectById(studentRegistration);

        if (!Objects.isNull(studentRegistration.getRefundType())&&registration.getRefundType()==0&&studentRegistration.getFeeExamine()==3){
            try {
                String orderRefundNumber= CommonUtil.generateOrderId();
                String fee=registration.getFee().multiply(new BigDecimal(100)).toBigInteger().toString();
                OrganizationPayConfig organizationPayConfig;
                if (Objects.isNull(registration.getActivityId())){
                    Contest contest = contestMapper.selectById(registration.getContestId());
                     organizationPayConfig = organizationPayConfigMapper.byOrganizationId(contest.getCreateUserId());
                }else {
                    Activity activity = activityMapper.selectById(registration.getActivityId());
                     organizationPayConfig = organizationPayConfigMapper.byOrganizationId(activity.getPositionId());
                }
                MyWXPayConfig wxPayConfig = new MyWXPayConfig();
                wxPayConfig.setAppID(organizationPayConfig.getAppId());
                wxPayConfig.setKey(organizationPayConfig.getKeyId());
                wxPayConfig.setMchID(organizationPayConfig.getMchId());
                WXPay wxPay = new WXPay(wxPayConfig);
                Map<String, String> data = new HashMap<>();
                String nonceStr = WXPayUtil.generateNonceStr();
                //随机字符串
                data.put("nonce_str", nonceStr);
                //商户订单号
                data.put("out_trade_no", registration.getOrderCode());
                //商户退款单号
                data.put("out_refund_no", orderRefundNumber);
                //订单金额
                data.put("total_fee", fee);
                //退款金额
                data.put("refund_fee", fee);
                //退款结果通知url
                data.put("notify_url", url + "/wx/callback/refundContest");
                Map<String, String> result = wxPay.refund(data);
                if (result != null) {
                    String returnMsg = result.get("return_msg");
                    String returnCode = result.get("return_code");
                    if ("OK".equals(returnMsg) && "SUCCESS".equals(returnCode)) {
                        String resultCode = result.get("result_code");
                        if ("SUCCESS".equals(resultCode)) {
                            registration.setRefundPerson(user.getNickname());
                            registration.setRefundPersonId(user.getId());
                            studentRegistrationMapper.updateById(registration);
                            return true;
                        }
                        String errCodeDes = result.get("err_code_des");
                        log.error("退款申请失败->" + errCodeDes);

                    } else {
                        TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
                        log.error("退款申请失败->" + returnMsg);
                    }
                }
            }catch (Exception e){

            }
        }else {
        studentRegistration.setRefundDate(new Date());
        studentRegistration.setRefundPerson(user.getNickname());
        studentRegistration.setRefundPersonId(user.getId());
        studentRegistration.setExamine(2);
        studentRegistrationMapper.updateById(studentRegistration);
        if (registration.getEntryType()==2&&!Objects.isNull(registration.getTeamId())){
                contestFormTeamMapper.delete(new QueryWrapper<ContestFormTeam>()
                        .eq("team_id",registration.getTeamId()));
        }
        }
        return true;
    }

    @Override
    @Transactional
    public Map add(List<StudentRegistration> studentRegistrations) throws JsonProcessingException {
        User user = UserThreadLocal.get();
        for (StudentRegistration studentRegistration : studentRegistrations) {
            StudentRegistration one1 = studentRegistrationMapper.selectOne(new QueryWrapper<StudentRegistration>()
                    .eq("contest_id", studentRegistration.getContestId())
                    .eq("id_card", studentRegistration.getIdCard()));
            if (!Objects.isNull(one1))
                continue;
            Map<String, Object> map = new HashMap<>();
            studentRegistration.setCreateUserId(user.getId());
            studentRegistration.setExamine(1);
            studentRegistration.setIsBatch(1);
            Contest contest1 = contestMapper.selectById(studentRegistration.getContestId());
            if (contest1.getIsUpload()==0){
                studentRegistration.setIsWorks(1);
                studentRegistration.setWorksExamine(1);
            }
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
            List<RegistrationGroup> groups = registrationGroupMapper.selectList(new QueryWrapper<RegistrationGroup>()
                    .eq("contest_id", studentRegistration.getContestId()));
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

            if (contest1.getIsFee()==1){
                studentRegistration.setIsFee(1);
                studentRegistration.setFeeExamine(1);
                studentRegistration.setFeeType(1);
                studentRegistration.setFee(contest1.getEntryFee());
            }
            if (contest1.getIsFee()==0)
                studentRegistration.setIsFee(0);
//            Student student = studentMapper.selectOne(new QueryWrapper<Student>()
//                    .eq("id_card", studentRegistration.getIdCard()));
//            studentRegistration.setStuId(student.getId());
//            studentRegistration.setCreateUserId(student.getUserId());
            BatchRegistrationMessage batchRegistrationMessage = batchRegistrationMessageMapper.selectById(studentRegistration.getBatchId());

            BatchTeacher batchTeacher = batchTeacherMapper.selectById(batchRegistrationMessage.getBatchTeacherId());
            studentRegistration.setCreateUserId(batchTeacher.getTeacherId());
            studentRegistrationMapper.insert(studentRegistration);
            batchRegistrationMessage.setContestFormId(studentRegistration.getId());
            batchRegistrationMessage.setName(studentRegistration.getStuName());
            batchRegistrationMessage.setPhone(studentRegistration.getPhone());
            batchRegistrationMessageMapper.updateById(batchRegistrationMessage);

            if (studentRegistration.getEntryType()==2){
                ContestFormTeam contestFormTeam = new ContestFormTeam();
                contestFormTeam.setIsLeader(1);
                contestFormTeam.setState(1);
                contestFormTeam.setHasCancel(0);
                contestFormTeam.setCreateUserId(batchTeacher.getTeacherId());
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
                studentRegistration.setIsFormal(1);
                studentRegistrationMapper.updateById(studentRegistration);
                contestFormTeam.setContestFormId(studentRegistration.getId());
                contestFormTeam.setLimitNum(studentRegistration.getMembersNumber()+1);
                contestFormTeam.setStudentId(studentRegistration.getStuId());
                contestFormTeam.setContestId(studentRegistration.getContestId());
                String birth = IdcardUtil.getBirth(studentRegistration.getIdCard());
                contestFormTeam.setBirthday(birth);
                contestFormTeam.setTeamId(random);
                contestFormTeamMapper.insert(contestFormTeam);
                for (ContestFormTeam team : studentRegistration.getTeams()) {
                    team.setTeamId(random);
                    team.setContestFormId(studentRegistration.getId());
                    team.setIsLeader(2);
                    team.setContestId(contest1.getId());
                    Student student1 = studentMapper.selectOne(new QueryWrapper<Student>()
                            .eq("id_card", team.getIdCard()));
                    team.setCreateUserId(batchTeacher.getTeacherId());
                    contestFormTeamMapper.insert(team);
                }
            }
//            StudentRegistration registration = studentRegistrationMapper.selectOne(new QueryWrapper<StudentRegistration>()
//                    .eq("stu_id", studentRegistration.getStuId())
//                    .eq("contest_id", studentRegistration.getContestId()));
            ContestResult contestResult = new ContestResult();
            contestResult.setContestId(studentRegistration.getContestId());
            contestResult.setContestFormId(studentRegistration.getId());
            contestResult.setContestExtendId(points.get(0).getId());
            contestResultMapper.insert(contestResult);

            ContestResult resultServiceOne = contestResultMapper.selectOne(new QueryWrapper<ContestResult>()
                    .eq("contest_form_id", studentRegistration.getId()));
            AttendanceInstall one = attendanceInstallMapper.selectOne(new QueryWrapper<AttendanceInstall>()
                    .eq("contest_extend_id", points.get(1).getId())
                    .eq("registration_group_id", studentRegistration.getRegistrationGroupId())
                    .eq("registration_group_type_id", studentRegistration.getRegistrationGroupTypeId()));
            if (!Objects.isNull(one))
                insertAttendance(studentRegistration,points.get(1).getId(),studentRegistration.getRegistrationGroupId(),studentRegistration.getRegistrationGroupTypeId());
            contestResultMapper.updateById(resultServiceOne);
            ContestResult contestResult1 = new ContestResult();
            contestResult1.setContestExtendId(points.get(1).getId());
            contestResult1.setState(0);
            contestResult1.setContestId(studentRegistration.getContestId());
            contestResult1.setContestFormId(studentRegistration.getId());
            contestResultMapper.insert(contestResult1);

            Message message = messageMapper.selectOne(new QueryWrapper<Message>().eq("contest_extend_id", points.get(0).getId()));
            if (!Objects.isNull(message)) {
                MessageConfirm messageConfirm = new MessageConfirm();
                messageConfirm.setContestId(studentRegistration.getContestId());
                messageConfirm.setContestExtendId(points.get(0).getId());
                messageConfirm.setContestFormId(studentRegistration.getId());
                messageConfirm.setConteName(contest1.getContestName());
                messageConfirm.setCreateUserId(studentRegistration.getCreateUserId());
                messageConfirm.setIsConfirm(0);
                messageConfirmMapper.insert(messageConfirm);
            }
        }
        return null;
    }

    @Override
    public Map xyAdd(StudentRegistration studentRegistration) throws JsonProcessingException {
        StudentRegistration one1 = studentRegistrationMapper.selectOne(new QueryWrapper<StudentRegistration>()
                .eq("contest_id", studentRegistration.getContestId())
                .eq("id_card", studentRegistration.getIdCard()));

        if (!Objects.isNull(one1))
            throw new MyException("该学员已经报名该赛事!!!");
        User user = UserThreadLocal.get();
        Map<String, Object> map = new HashMap<>();
        studentRegistration.setCreateUserId(user.getId());
        studentRegistration.setExamine(1);
        studentRegistration.setIsBatch(1);
        Contest contest1 = contestMapper.selectById(studentRegistration.getContestId());
        if (contest1.getIsUpload()==0){
            studentRegistration.setIsWorks(1);
            studentRegistration.setWorksExamine(1);
        }
        if (contest1.getIsFee()==0){
            studentRegistration.setIsFee(0);
        }else {
            studentRegistration.setIsFee(1);
            studentRegistration.setFeeExamine(1);
            studentRegistration.setFeeType(1);
        }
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
        Student student = studentMapper.selectOne(new QueryWrapper<Student>()
                .eq("id_card",studentRegistration.getIdCard()));
        if (Objects.isNull(student))
            throw  new MyException("该学员未绑定用户，请绑定用户再试！！！");
        studentRegistration.setStuId(student.getId());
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
        //studentRegistration.setPointId(points.get(0).getId());


        studentRegistration.setStuId(student.getId());
        studentRegistration.setCreateUserId(student.getUserId());
        studentRegistrationMapper.insert(studentRegistration);
        List<RegistrationCompetitionPoint> points = registrationCompetitionPointMapper.selectList(
                new QueryWrapper<RegistrationCompetitionPoint>()
                        .eq("contest_id",studentRegistration.getContestId())
                        .orderByAsc("create_time"));
        if (studentRegistration.getPointId().equals(points.get(0))){
            AttendanceInstall one = attendanceInstallMapper.selectOne(new QueryWrapper<AttendanceInstall>()
                    .eq("contest_extend_id", points.get(1).getId())
                    .eq("registration_group_id", studentRegistration.getRegistrationGroupId())
                    .eq("registration_group_type_id", studentRegistration.getRegistrationGroupTypeId()));
            if (!Objects.isNull(one))
                insertAttendance(studentRegistration,points.get(1).getId(),studentRegistration.getRegistrationGroupId(),studentRegistration.getRegistrationGroupTypeId());

        }else {
            AttendanceInstall one = attendanceInstallMapper.selectOne(new QueryWrapper<AttendanceInstall>()
                    .eq("contest_extend_id", studentRegistration.getPointId())
                    .eq("registration_group_id", studentRegistration.getRegistrationGroupId())
                    .eq("registration_group_type_id", studentRegistration.getRegistrationGroupTypeId()));
            if (!Objects.isNull(one))
                insertAttendance(studentRegistration,studentRegistration.getPointId(),studentRegistration.getRegistrationGroupId(),studentRegistration.getRegistrationGroupTypeId());

        }

        if (studentRegistration.getEntryType()==2){
            studentRegistration.setMembersNumber(studentRegistration.getTeams().size());
            studentRegistrationMapper.updateById(studentRegistration);
            ContestFormTeam contestFormTeam = new ContestFormTeam();
            contestFormTeam.setIsLeader(1);
            contestFormTeam.setState(0);
            contestFormTeam.setHasCancel(0);
            contestFormTeam.setCreateUserId(student.getUserId());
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
            studentRegistration.setIsFormal(1);
            studentRegistrationMapper.updateById(studentRegistration);
            contestFormTeam.setContestFormId(studentRegistration.getId());
            contestFormTeam.setLimitNum(studentRegistration.getTeams().size()+1);
            contestFormTeam.setStudentId(studentRegistration.getStuId());
            contestFormTeam.setContestId(studentRegistration.getContestId());
            String birth = IdcardUtil.getBirth(studentRegistration.getIdCard());
            contestFormTeam.setBirthday(birth);
            contestFormTeam.setTeamId(random);
            contestFormTeamMapper.insert(contestFormTeam);

            for (ContestFormTeam team : studentRegistration.getTeams()) {
                team.setTeamId(random);
                team.setContestFormId(studentRegistration.getId());
                team.setIsLeader(2);
                team.setContestId(contest1.getId());
                Student student1 = studentMapper.selectOne(new QueryWrapper<Student>()
                        .eq("id_card", team.getIdCard()));
                team.setCreateUserId(student1.getUserId());
                contestFormTeamMapper.insert(team);
            }
        }
        StudentRegistration registration = studentRegistrationMapper.selectOne(new QueryWrapper<StudentRegistration>()
                .eq("stu_id", studentRegistration.getStuId())
                .eq("contest_id", studentRegistration.getContestId()));
        ContestResult contestResult = new ContestResult();
        contestResult.setContestId(studentRegistration.getContestId());
        contestResult.setContestFormId(registration.getId());
        contestResult.setContestExtendId(studentRegistration.getPointId());
        contestResultMapper.insert(contestResult);
        return map;
    }

    @Override
    public void download(List<StudentRegistration> studentRegistrations,HttpServletResponse response) throws Exception {
        List<Long> collect = studentRegistrations.stream().map(StudentRegistration::getId).collect(Collectors.toList());
        List<StudentRegistration> studentRegistrations1 = studentRegistrationMapper.selectBatchIds(collect);
        //ZipFileUtils.dowloadToZip(studentRegistrations1,response);
        ZipFileUtils.dowloadToZipgai(studentRegistrations1,response);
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
    public IPage<StudentRegistration> cxsssybm(UserVo vo) {
        IPage<StudentRegistration> page = new Page<>(vo.getPage(),vo.getSize());
        page = studentRegistrationMapper.cxsssybm(page,vo);
        for (int i = 0;i<page.getRecords().size();i++){
            List<RegistrationCompetitionPoint> points = registrationCompetitionPointMapper.selectList(new QueryWrapper<RegistrationCompetitionPoint>()
                    .eq("contest_id", page.getRecords().get(i).getContestId()).orderByDesc("enable"));
            page.getRecords().get(i).setPointName(points.get(0).getPointName());
        }
        return page;
    }

    @Override
    public IPage<StudentRegistration> cxhdsybm(UserVo vo) {
        IPage<StudentRegistration> page = new Page<>(vo.getPage(),vo.getSize());
        page = studentRegistrationMapper.cxhdsybm(page,vo);
        return page;
    }

    @Override
    public long contestSum(UserVo vo) {
        long count = studentRegistrationMapper.contestSum(vo);
        return count;
    }

    @Override
    public Double contestbs(Long id, Integer i) {
        Double contestbs = studentRegistrationMapper.contestbs(id, i);
        return contestbs;
    }

    @Override
    public Double contestls(Long id, Integer i) {
        Double contestbs = studentRegistrationMapper.contestls(id, i);
        return contestbs;
    }

    @Override
    public Double activityyear(Integer id, String i) {
        Double contestbs = studentRegistrationMapper.activityyear(id, i);
        return contestbs;
    }

    @Override
    public Double activityToone(Long id, Integer i) {
        Double contestbs = studentRegistrationMapper.activityToone(id, i);
        return contestbs;
    }

    /**
     * 签到表创建
     * @param registration
     * @param id
     */
    public void insertAttendance(StudentRegistration registration,Long id,Long registrationGroupId,Long registrationGroupTypeId ){
        Attendance attendance = new Attendance();
        attendance.setIsAttendance(0);
        attendance.setRegistrationGroupId(registrationGroupId);
        attendance.setRegistrationGroupTypeId(registrationGroupTypeId);
        attendance.setContestExtendId(id);
        attendance.setContestId(registration.getContestId());
        attendance.setContentFormId(registration.getId());
        attendanceMapper.insert(attendance);
    }

    /**
     * 下载多个文件转zip压缩包
     *
     * @param mediaFileEntityList
     * @param response
     * @throws Exception
     */
    public void dowloadToZip(List<StudentRegistration> mediaFileEntityList, HttpServletResponse response) throws Exception {

        int i = 0;
        //如果有附件 进行zip处理
        if (mediaFileEntityList != null && mediaFileEntityList.size() > 0) {
            try {
                //被压缩文件流集合
                InputStream[] srcFiles = new InputStream[mediaFileEntityList.size()];
                //被压缩文件名称
                String[] srcFileNames = new String[mediaFileEntityList.size()];
                for (StudentRegistration entity : mediaFileEntityList) {
                    //以下代码为获取图片inputStream
                    URL urlObj = new URL(entity.getWorks());
                    FileInputStream ins = new FileInputStream(urlObj.getFile());
                    if (ins == null) {
                        continue;
                    }
                    //塞入流数组中
                    srcFiles[i] = ins;
                    srcFileNames[i] = entity.getStuName();
                    i++;
                }
                response.setCharacterEncoding("UTF-8");
                response.setHeader("Content-Disposition", "attachment;filename=" + URLEncoder.encode("下载.zip", "UTF-8"));
                //多个文件压缩成压缩包返回
                ZipUtil.zip(response.getOutputStream(), srcFileNames, srcFiles);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

    }

}
