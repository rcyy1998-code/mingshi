package com.yq.ms.service.teacher.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.config.MyException;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.commodity.CommodityInformation;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.contestAndactivity.ActivityContestTeacher;
import com.yq.ms.entity.jw.JwCourse;
import com.yq.ms.entity.jw.JwSemesterClassroomCourse;
import com.yq.ms.entity.jw.JwSpeciality;
import com.yq.ms.entity.organization.Organization;
import com.yq.ms.entity.permission.User;
import com.yq.ms.entity.permission.UserRole;
import com.yq.ms.entity.teacher.*;
import com.yq.ms.mapper.contestAndactivity.ActivityContestTeacherMapper;
import com.yq.ms.mapper.jw.JwCourseMapper;
import com.yq.ms.mapper.jw.JwSemesterClassroomCourseMapper;
import com.yq.ms.mapper.jw.JwSpecialityMapper;
import com.yq.ms.mapper.organization.OrganizationMapper;
import com.yq.ms.mapper.teacher.*;
import com.yq.ms.service.jw.JwSpecialityService;
import com.yq.ms.service.teacher.TeacherAppointRecordService;
import com.yq.ms.service.teacher.TeacherInformationService;
import com.yq.ms.utils.DateTimeUtil;
import com.yq.ms.utils.MD5Util;
import com.yq.ms.utils.UniqueUtil;
import com.yq.ms.vo.TeacherInformationVo;
import org.apache.poi.ss.formula.functions.T;
import org.apache.poi.ss.usermodel.DateUtil;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * <p>
 * 老师信息 服务实现类
 * </p>
 *
 * @author zh
 * @since 2024-07-04
 */
@Service
@Transactional
public class TeacherInformationServiceImpl extends ServiceImpl<TeacherInformationMapper, TeacherInformation> implements TeacherInformationService {

    @Resource
    TeacherInformationMapper teacherInformationMapper;
    @Resource
    OrganizationMapper organizationMapper;
    @Resource
    TeacherTeamMemberMapper teacherTeamMemberMapper;
    @Resource
    TeacherJwSpecialityMapper teacherJwSpecialityMapper;
    @Resource
    TeacherJwSpecialityBxMapper teacherJwSpecialityBxMapper;
    @Resource
    JwSpecialityMapper jwSpecialityMapper;
    @Resource
    TeacherAppointRecordMapper teacherAppointRecordMapper;
    @Resource
    TeacherAllocationRecordMapper teacherAllocationRecordMapper;
    @Resource
    ActivityContestTeacherMapper activityContestTeacherMapper;
    @Resource
    JwSemesterClassroomCourseMapper jwSemesterClassroomCourseMapper;
    @Resource
    JwCourseMapper jwCourseMapper;
    @Resource
    TeacherAppointRecordService teacherAppointRecordService;

    @Override
    public void add(TeacherInformation teacherInformation) {
        QueryWrapper<TeacherInformation> queryWrapper1=new QueryWrapper<>();
        queryWrapper1.eq("id_card",teacherInformation.getIdCard());
        queryWrapper1.eq("type",teacherInformation.getType());
        queryWrapper1.eq("audit_state",1);
        queryWrapper1.eq("newest",1);
        queryWrapper1.eq("state",0);
        Long aLong1 = teacherInformationMapper.selectCount(queryWrapper1);
        if (aLong1>0){
            throw new MyException("身份证号重复");
        }

        QueryWrapper<TeacherInformation> queryWrapper2=new QueryWrapper<>();
        queryWrapper2.eq("phone",teacherInformation.getPhone());
        queryWrapper2.eq("type",teacherInformation.getType());
        queryWrapper2.eq("newest",1);
        queryWrapper2.eq("state",0);
        Long aLong2 = teacherInformationMapper.selectCount(queryWrapper2);
        if (aLong2>0){
            throw new MyException("手机号重复");
        }

        teacherInformation.setUniqueId(UniqueUtil.generateNo());
        teacherInformation.setOrganizationId(UserThreadLocal.get().getOrganizationId());
        teacherInformation.setState(null);//审核中
        teacherInformation.setAuditState(0);//审核中
        teacherInformation.setNewest(1);//审核版本
        teacherInformation.setCreateUserId(UserThreadLocal.get().getId());
        teacherInformationMapper.insert(teacherInformation);

        List<TeacherJwSpeciality> list = teacherInformation.getList();
        if (list!=null){
            for (int i = 0; i < list.size(); i++) {
                TeacherJwSpeciality teacherJwSpeciality = list.get(i);
                teacherJwSpeciality.setTeacherId(teacherInformation.getId());
                teacherJwSpecialityMapper.insert(teacherJwSpeciality);
            }
        }

    }

    @Override
    public void update(TeacherInformation teacherInformation) {
        QueryWrapper<TeacherInformation> queryWrapper1=new QueryWrapper<>();
        queryWrapper1.eq("id_card",teacherInformation.getIdCard());
        queryWrapper1.eq("type",teacherInformation.getType());
//        queryWrapper1.eq("newest",1);
        queryWrapper1.eq("audit_state",1);
        queryWrapper1.eq("state",0);
        queryWrapper1.notIn("id",teacherInformation.getId());

        Long aLong1 = teacherInformationMapper.selectCount(queryWrapper1);
        if (aLong1>0){
            throw new MyException("身份证号重复");
        }

        QueryWrapper<TeacherInformation> queryWrapper2=new QueryWrapper<>();
        queryWrapper2.eq("phone",teacherInformation.getPhone());
        queryWrapper2.eq("type",teacherInformation.getType());
//        queryWrapper2.eq("newest",1);
        queryWrapper2.eq("audit_state",1);
        queryWrapper2.eq("state",0);
        queryWrapper2.notIn("id",teacherInformation.getId());
        Long aLong2 = teacherInformationMapper.selectCount(queryWrapper2);
        if (aLong2>0){
            throw new MyException("手机号重复");
        }
        TeacherInformation teacher = teacherInformationMapper.selectById(teacherInformation.getId());

        QueryWrapper<TeacherInformation> oq=new QueryWrapper<>();
        oq.eq("unique_id",teacher.getUniqueId());
        oq.eq("newest",0);
        TeacherInformation teacherInformation1 = teacherInformationMapper.selectOne(oq);
        if (teacherInformation1!=null){
            teacherInformationMapper.sc(teacherInformation1.getId());
            teacherJwSpecialityMapper.sc(teacherInformation1.getId());
        }
        teacherInformation.setId(null);
        teacherInformation.setUniqueId(teacher.getUniqueId());
        teacherInformation.setAuditState(0);
        teacherInformation.setNewest(0);
        teacherInformation.setOrganizationId(UserThreadLocal.get().getOrganizationId());
        teacherInformationMapper.insert(teacherInformation);


        List<TeacherJwSpeciality> list = teacherInformation.getList();
        if (list!=null){
            for (int i = 0; i < list.size(); i++) {
                TeacherJwSpeciality teacherJwSpeciality = list.get(i);
                teacherJwSpeciality.setId(null);
                teacherJwSpeciality.setTeacherId(teacherInformation.getId());
                teacherJwSpecialityMapper.insert(teacherJwSpeciality);
            }
        }

    }

    @Override
    public void delete(TeacherInformation teacherInformation) {
        TeacherInformation teacherInformation1 = teacherInformationMapper.selectById(teacherInformation.getId());
        QueryWrapper<TeacherJwSpeciality> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("teacher_id",teacherInformation.getId());
        teacherJwSpecialityMapper.delete(queryWrapper);

        QueryWrapper<TeacherInformation> queryWrapper1=new QueryWrapper<>();
        queryWrapper1.eq("unique_id",teacherInformation1.getUniqueId());
        teacherInformationMapper.delete(queryWrapper1);
    }

    @Override
    public void audit(TeacherInformation teacherInformation) {
        TeacherInformation teacher = teacherInformationMapper.selectById(teacherInformation.getId());
        QueryWrapper<TeacherInformation> queryWrapper1=new QueryWrapper<>();
        queryWrapper1.eq("id_card",teacherInformation.getIdCard());
        queryWrapper1.eq("type",teacherInformation.getType());
        queryWrapper1.eq("newest",1);
        queryWrapper1.eq("state",0);
        queryWrapper1.notIn("unique_id",teacher.getUniqueId());

        Long aLong1 = teacherInformationMapper.selectCount(queryWrapper1);
        if (aLong1>0){
            throw new MyException("身份证号重复");
        }

        QueryWrapper<TeacherInformation> queryWrapper2=new QueryWrapper<>();
        queryWrapper2.eq("phone",teacherInformation.getPhone());
        queryWrapper2.eq("type",teacherInformation.getType());
        queryWrapper2.eq("newest",1);
        queryWrapper2.eq("audit_state",0);
        queryWrapper1.notIn("unique_id",teacher.getUniqueId());
        Long aLong2 = teacherInformationMapper.selectCount(queryWrapper2);
        if (aLong2>0){
            throw new MyException("手机号重复");
        }
        teacher.setAuditTime(new Date());
        teacher.setAuditUserId(UserThreadLocal.get().getId());
        teacher.setAuditState(teacherInformation.getAuditState());
        teacher.setAuditExplain(teacherInformation.getAuditExplain());

        if (teacherInformation.getAuditState()==1){
            Long teacherId = teacher.getId();
            //审核通过
            QueryWrapper<TeacherInformation> oq=new QueryWrapper<>();
            oq.eq("unique_id",teacher.getUniqueId());
            oq.eq("newest",1);
            oq.eq("audit_state",1);
            TeacherInformation teacherInformation1 = teacherInformationMapper.selectOne(oq);
            teacher.setState(0);
            if (teacherInformation1==null){
                teacher.setNewest(1);
                teacherInformationMapper.updateById(teacher);
                //聘任记录
                TeacherAppointRecord teacherAppointRecord=new TeacherAppointRecord();
                teacherAppointRecord.setTeacherId(teacher.getId());
                teacherAppointRecord.setState(0);
                teacherAppointRecordMapper.insert(teacherAppointRecord);

                //分配记录
                TeacherAllocationRecord teacherAllocationRecord=new TeacherAllocationRecord();
                teacherAllocationRecord.setTeacherId(teacher.getId());
                teacherAllocationRecord.setOrganizationId(teacher.getOrganizationId());
                teacherAllocationRecord.setTeacherType(teacher.getType());
                teacherAllocationRecord.setBeginTime(new Date());
                teacherAllocationRecord.setOverTime(DateTimeUtil.getDateAfter(new Date(),36500));
                teacherAllocationRecord.setType(1);
                teacherAllocationRecord.setAuditState(1);
                teacherAllocationRecord.setAuditTime(new Date());
                teacherAllocationRecordMapper.insert(teacherAllocationRecord);
                teacherInformationMapper.updateById(teacher);
            }else {

                teacherInformationMapper.sc(teacher.getId());
                teacherJwSpecialityMapper.sc(teacherInformation1.getId());
                teacherJwSpecialityBxMapper.sc(teacherInformation1.getId());

                teacher.setId(teacherInformation1.getId());
                teacher.setCreateTime(teacherInformation1.getCreateTime());
                teacher.setNewest(1);
                teacherInformationMapper.updateById(teacher);
            }

            //大类
            QueryWrapper<TeacherJwSpeciality> queryWrapper=new QueryWrapper<>();
            queryWrapper.eq("teacher_id",teacherId);
            List<TeacherJwSpeciality> teacherJwSpecialities = teacherJwSpecialityMapper.selectList(queryWrapper);
            for (int i = 0; i < teacherJwSpecialities.size(); i++) {
                TeacherJwSpeciality teacherJwSpeciality = teacherJwSpecialities.get(i);
                teacherJwSpeciality.setId(null);
                teacherJwSpeciality.setTeacherId(teacher.getId());
                teacherJwSpecialityMapper.insert(teacherJwSpeciality);
            }
        }
    }

    @Override
    public IPage<TeacherInformation> page(TeacherInformationVo vo) {
        IPage<TeacherInformation> iPage=new Page<>(vo.getPage(),vo.getSize());
        QueryWrapper<TeacherInformation> queryWrapper=new QueryWrapper<>();
        if (vo.getOrganizationId()!=null){
            queryWrapper.eq("organization_id", vo.getOrganizationId());
        }else {
            queryWrapper.eq("organization_id", UserThreadLocal.get().getOrganizationId());
        }


        if (vo.getType()!=null ){
            queryWrapper.eq("type",vo.getType());
        }
        if (vo.getPhone()!=null && !vo.getPhone().equals("")){
            queryWrapper.like("phone",vo.getPhone());
        }
        if (vo.getName()!=null && !vo.getName().equals("")){
            queryWrapper.like("name",vo.getName());
        }
        if (vo.getState()!=null && vo.getState()==1){
            if (vo.getLblx()!=null && vo.getLblx()==1){
                queryWrapper.eq("audit_state",1);
            }else {
                queryWrapper.in("audit_state",1,2);
            }
            queryWrapper.eq("newest",1);
        }
        if (vo.getState()!=null && vo.getState()==0){
            queryWrapper.eq("audit_state",0);
        }

//        if (vo.getState()!=null ){
//            queryWrapper.eq("audit_state",vo.getState());
//        }
        queryWrapper.orderByDesc("id");
        teacherInformationMapper.selectPage(iPage,queryWrapper);
        for (int i = 0; i < iPage.getRecords().size(); i++) {
            Organization organization = organizationMapper.selectById(iPage.getRecords().get(i).getOrganizationId());
            if (organization!=null){
                iPage.getRecords().get(i).setOrganizationName(organization.getName());
            }

            QueryWrapper<TeacherTeamMember> queryWrapper1=new QueryWrapper<>();
            queryWrapper1.eq("ms_id",iPage.getRecords().get(i).getId());
            queryWrapper1.eq("audit_state",1);
            queryWrapper1.eq("ms_audit_state",1);
            Long aLong = teacherTeamMemberMapper.selectCount(queryWrapper1);
            iPage.getRecords().get(i).setQxjssl(aLong);
            iPage.getRecords().get(i).setJsSum(aLong);
            Long ss = activityContestTeacherMapper.selectCount(new QueryWrapper<ActivityContestTeacher>()
                    .eq("teacher_id", iPage.getRecords().get(i).getId()).isNull("activity_id"));
            iPage.getRecords().get(i).setSsSum(ss);
            Long hd = activityContestTeacherMapper.selectCount(new QueryWrapper<ActivityContestTeacher>()
                    .eq("teacher_id", iPage.getRecords().get(i).getId()).isNull("contest_id"));
            iPage.getRecords().get(i).setHdSum(hd);
            TeacherInformationVo vo1 = new TeacherInformationVo();
            vo1.setId(iPage.getRecords().get(i).getId());
            List<TeacherInformation> informations = teacherInformationMapper.list1(vo1);
            iPage.getRecords().get(i).setMsSum((long)informations.size());
            List<JwSemesterClassroomCourse> courses = jwSemesterClassroomCourseMapper.selectList(new QueryWrapper<JwSemesterClassroomCourse>()
                    .eq("teacher_id", iPage.getRecords().get(i).getId()).groupBy("course_id"));
            iPage.getRecords().get(i).setKcSum((long)courses.size());
            if (!Objects.isNull(vo.getType())) {
                PageVo vo2 = new PageVo();
                vo2.setId(iPage.getRecords().get(i).getId());
                List<TeacherAppointRecord> list = teacherAppointRecordService.list(vo2);
                iPage.getRecords().get(i).setZdSum((long)list.size());
//                if (vo.getType()==1){
//                    List<TeacherAllocationRecord> teacherAllocationRecords = teacherAllocationRecordMapper.selectList(new QueryWrapper<TeacherAllocationRecord>()
//                            .eq("teacher_id", iPage.getRecords().get(i).getId())
//                            .eq("teacher_type",1)
//                            .eq("audit_state",1)
//                            .groupBy("organization_id"));
//                    iPage.getRecords().get(i).setZdSum((long)teacherAllocationRecords.size());
//                }else  if (vo.getType()==2){
//                    List<TeacherAllocationRecord> teacherAllocationRecords = teacherAllocationRecordMapper.selectList(new QueryWrapper<TeacherAllocationRecord>()
//                            .eq("teacher_id", iPage.getRecords().get(i).getId())
//                            .eq("teacher_type",2)
//                            .eq("audit_state",1)
//                            .groupBy("organization_id"));
//                    iPage.getRecords().get(i).setZdSum((long)teacherAllocationRecords.size());
//                }else {
//                    List<TeacherAllocationRecord> teacherAllocationRecords = teacherAllocationRecordMapper.selectList(new QueryWrapper<TeacherAllocationRecord>()
//                            .eq("teacher_id", iPage.getRecords().get(i).getId())
//                            .eq("teacher_type",3)
//                            .eq("audit_state",1)
//                            .groupBy("organization_id"));
//                    iPage.getRecords().get(i).setZdSum((long)teacherAllocationRecords.size());
//                }
            }
        }
        return iPage;
    }

    @Override
    public IPage<TeacherInformation> pageSzgl(TeacherInformationVo vo) {
        IPage<TeacherInformation> iPage=new Page<>(vo.getPage(),vo.getSize());
        teacherInformationMapper.pageSzgl(iPage,vo);

        for (int i = 0; i < iPage.getRecords().size(); i++) {
            Organization organization = organizationMapper.selectById(iPage.getRecords().get(i).getOrganizationId());
            if (organization!=null){
                iPage.getRecords().get(i).setOrganizationName(organization.getName());
            }

            QueryWrapper<TeacherTeamMember> queryWrapper1=new QueryWrapper<>();
            queryWrapper1.eq("ms_id",iPage.getRecords().get(i).getId());
            queryWrapper1.eq("audit_state",1);
            queryWrapper1.eq("ms_audit_state",1);
            Long aLong = teacherTeamMemberMapper.selectCount(queryWrapper1);
            iPage.getRecords().get(i).setQxjssl(aLong);
            iPage.getRecords().get(i).setJsSum(aLong);
            Long ss = activityContestTeacherMapper.selectCount(new QueryWrapper<ActivityContestTeacher>()
                    .eq("teacher_id", iPage.getRecords().get(i).getId()).isNull("activity_id"));
            iPage.getRecords().get(i).setSsSum(ss);
            Long hd = activityContestTeacherMapper.selectCount(new QueryWrapper<ActivityContestTeacher>()
                    .eq("teacher_id", iPage.getRecords().get(i).getId()).isNull("contest_id"));
            iPage.getRecords().get(i).setHdSum(hd);
            TeacherInformationVo vo1 = new TeacherInformationVo();
            vo1.setId(iPage.getRecords().get(i).getId());
            List<TeacherInformation> informations = teacherInformationMapper.list1(vo1);
            iPage.getRecords().get(i).setMsSum((long)informations.size());
            List<JwSemesterClassroomCourse> courses = jwSemesterClassroomCourseMapper.selectList(new QueryWrapper<JwSemesterClassroomCourse>()
                    .eq("teacher_id", iPage.getRecords().get(i).getId()).groupBy("semester_id","organization_id","course_id"));
            iPage.getRecords().get(i).setKcSum((long)courses.size());
            if (!Objects.isNull(vo.getType())) {
                PageVo vo2 = new PageVo();
                vo2.setId(iPage.getRecords().get(i).getId());
                List<TeacherAppointRecord> list = teacherAppointRecordService.list(vo2);
                iPage.getRecords().get(i).setZdSum((long)list.size());
//                if (vo.getType()==1){
//                    List<TeacherAllocationRecord> teacherAllocationRecords = teacherAllocationRecordMapper.selectList(new QueryWrapper<TeacherAllocationRecord>()
//                            .eq("teacher_id", iPage.getRecords().get(i).getId())
//                            .eq("teacher_type",1)
//                            .eq("audit_state",1)
//                            .groupBy("organization_id"));
//                    iPage.getRecords().get(i).setZdSum((long)teacherAllocationRecords.size());
//                }else  if (vo.getType()==2){
//                    List<TeacherAllocationRecord> teacherAllocationRecords = teacherAllocationRecordMapper.selectList(new QueryWrapper<TeacherAllocationRecord>()
//                            .eq("teacher_id", iPage.getRecords().get(i).getId())
//                            .eq("teacher_type",2)
//                            .eq("audit_state",1)
//                            .groupBy("organization_id"));
//                    iPage.getRecords().get(i).setZdSum((long)teacherAllocationRecords.size());
//                }else {
//                    List<TeacherAllocationRecord> teacherAllocationRecords = teacherAllocationRecordMapper.selectList(new QueryWrapper<TeacherAllocationRecord>()
//                            .eq("teacher_id", iPage.getRecords().get(i).getId())
//                            .eq("teacher_type",3)
//                            .eq("audit_state",1)
//                            .groupBy("organization_id"));
//                    iPage.getRecords().get(i).setZdSum((long)teacherAllocationRecords.size());
//                }
            }
            Long id = iPage.getRecords().get(i).getId();
            QueryWrapper<TeacherJwSpeciality> queryWrapper=new QueryWrapper<>();
            queryWrapper.eq("teacher_id",id);
            List<TeacherJwSpeciality> teacherJwSpecialities = teacherJwSpecialityMapper.selectList(queryWrapper);
            String zgzc="";
            for (int j = 0; j < teacherJwSpecialities.size(); j++) {
                TeacherJwSpeciality teacherJwSpeciality = teacherJwSpecialities.get(j);
                Long jwSpecialityDlId = teacherJwSpeciality.getJwSpecialityDlId();
                Long jwSpecialityZyId = teacherJwSpeciality.getJwSpecialityZyId();
                JwSpeciality dl = jwSpecialityMapper.selectById(jwSpecialityDlId);
                JwSpeciality zy = jwSpecialityMapper.selectById(jwSpecialityZyId);
                String s7 = teacherJwSpeciality.getS7();
                if (zgzc.equals("")){
                    zgzc=dl.getName()+"-"+zy.getName();
                }else{
                    zgzc=zgzc+","+dl.getName()+"-"+zy.getName();
                }
            }
            iPage.getRecords().get(i).setZgzc(zgzc);
            List<TeacherJwSpeciality> tes = teacherJwSpecialityMapper.selectList(new QueryWrapper<TeacherJwSpeciality>()
                    .eq("teacher_id",iPage.getRecords().get(i)));
            if (!tes.isEmpty())
            iPage.getRecords().get(i).setZgzc(tes.get(0).getS7());

            if (vo.getType()==2){
                Long cxkcss = teacherInformationMapper.cxkcss(iPage.getRecords().get(i).getId());
                iPage.getRecords().get(i).setXgskcSum(cxkcss);
            }

        }
        return iPage;
    }


    @Override
    public IPage<TeacherInformation> pageJsc(TeacherInformationVo vo) {
        IPage<TeacherInformation> iPage=new Page<>(vo.getPage(),vo.getSize());
        QueryWrapper<TeacherInformation> queryWrapper=new QueryWrapper<>();
//        queryWrapper.eq("organization_id", UserThreadLocal.get().getOrganizationId());

        if (vo.getType()!=null ){
            queryWrapper.eq("type",vo.getType());
        }
        if (vo.getPhone()!=null && !vo.getPhone().equals("")){
            queryWrapper.like("phone",vo.getPhone());
        }
        if (vo.getName()!=null && !vo.getName().equals("")){
            queryWrapper.like("name",vo.getName());
        }
        if (vo.getState()!=null && vo.getState()==1){
            queryWrapper.eq("audit_state",1);
            queryWrapper.eq("newest",1);
            queryWrapper.eq("state",0);
        }
        if (vo.getState()!=null && vo.getState()==0){
            queryWrapper.eq("audit_state",0);
            queryWrapper.eq("newest",0);
        }
        queryWrapper.orderByDesc("id");
        teacherInformationMapper.selectPage(iPage,queryWrapper);
        for (int i = 0; i < iPage.getRecords().size(); i++) {
            Organization organization = organizationMapper.selectById(iPage.getRecords().get(i).getOrganizationId());
            if (organization!=null){
                iPage.getRecords().get(i).setOrganizationName(organization.getName());
            }
        }
        return iPage;
    }

    @Override
    public TeacherInformation get(TeacherInformationVo vo) {
        TeacherInformation teacherInformation = teacherInformationMapper.selectById(vo.getId());
        QueryWrapper<TeacherJwSpeciality> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("teacher_id",vo.getId());
        List<TeacherJwSpeciality> teacherJwSpecialities = teacherJwSpecialityMapper.selectList(queryWrapper);
        for (int i = 0; i < teacherJwSpecialities.size(); i++) {
            JwSpeciality dl = jwSpecialityMapper.selectById(teacherJwSpecialities.get(i).getJwSpecialityDlId());
            if (dl!=null){
                teacherJwSpecialities.get(i).setJwSpecialityDlName(dl.getName());
            }
            JwSpeciality zy = jwSpecialityMapper.selectById(teacherJwSpecialities.get(i).getJwSpecialityZyId());
            if (zy!=null){
                teacherJwSpecialities.get(i).setJwSpecialityZyName(zy.getName());
            }
        }
        teacherInformation.setList(teacherJwSpecialities);
        return teacherInformation;
    }

    @Override
    public TeacherInformation gjsfzcx(TeacherInformation teacherInformation) {
        QueryWrapper<TeacherInformation> queryWrapper22=new QueryWrapper<>();
        queryWrapper22.like("glsf",teacherInformation.getType());
        queryWrapper22.like("id_card",teacherInformation.getIdCard());
        queryWrapper22.eq("audit_state",1);
        List<TeacherInformation> teacherInformations = teacherInformationMapper.selectList(queryWrapper22);
        if (teacherInformations.size()==0){
            return null;
        }
        TeacherInformation teacherInformation1 = teacherInformations.get(0);
        QueryWrapper<TeacherJwSpeciality> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("teacher_id",teacherInformation1.getId());
        List<TeacherJwSpeciality> teacherJwSpecialities = teacherJwSpecialityMapper.selectList(queryWrapper);
        for (int i = 0; i < teacherJwSpecialities.size(); i++) {
            JwSpeciality dl = jwSpecialityMapper.selectById(teacherJwSpecialities.get(i).getJwSpecialityDlId());
            if (dl!=null){
                teacherJwSpecialities.get(i).setJwSpecialityDlName(dl.getName());
            }
            JwSpeciality zy = jwSpecialityMapper.selectById(teacherJwSpecialities.get(i).getJwSpecialityZyId());
            if (zy!=null){
                teacherJwSpecialities.get(i).setJwSpecialityZyName(zy.getName());
            }
        }
        teacherInformation1.setList(teacherJwSpecialities);
        return teacherInformation1;
    }

    @Override
    public IPage<JwCourse> kcList(PageVo vo) {
        Page<JwCourse> page = new Page<>(vo.getPage(), vo.getSize());
        List<JwSemesterClassroomCourse> courses = jwSemesterClassroomCourseMapper.selectList(new QueryWrapper<JwSemesterClassroomCourse>()
                .eq("teacher_id", vo.getId()).groupBy("course_id"));
        if (!courses.isEmpty()){
            List<Long> longs = courses.stream().map(JwSemesterClassroomCourse::getCourseId).collect(Collectors.toList());
            page = jwCourseMapper.selectPage(page,new QueryWrapper<JwCourse>()
                    .in("id",longs));
        }
        return page;
    }

    @Override
    public List<TeacherInformation> list1(TeacherInformationVo vo1) {
        List<TeacherInformation> informations = teacherInformationMapper.list1(vo1);
        return informations;
    }

}
