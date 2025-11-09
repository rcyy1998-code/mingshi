package com.yq.ms.entity.contestAndactivity.model;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.yq.ms.entity.common.PageVo;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import java.util.Date;
import java.util.List;

@Data
public class EventDynamicsModel extends PageVo {
    /**
     * 动态名称
     */
    private String  eventName;
    /**
     * 教师id
     */
    private Long  teacherId;
    /**
     * 赛事名称
     */
    private String  contestName;

    /**
     * 0-赛事动态   1-赛事成果
     */
    private Integer dynamicType;

    /**
     * 赛点名称
     */
    private String pointName;

    private String pointId;

    /**
     * 赛事id
     */
    private Long contestId;
    /**
     * 报名表id
     */
    private Long contestFormId;
    /**
     * 机构id
     */
    private Long  organId;

    /**
     * 学生id
     */
    private Long  stuId;
    /**
     *用户名
     */
    private String  userName;
    /**
     *电话
     */
    private String  phone;
    /**
     *参赛类型  1-个人  2-团体
     */
    private Integer entryType;
    /**
     *审核状态
     */
    private Integer examineType;
    /**
     * 作品审核状态
     */
    private Integer worksExamine;

    /**
     * 身份证
     */
    private String  idCard;
    /**
     *  展示图片
     */
    private String  exportUrl;

    /**
     *付费方式  0-微信  1-线下
     */
    private Integer feeType;

    /**
     * 0-待收费  1-已收费  2-待退费  3-已退费
     */
    private Integer feeExamine;

    @JSONField(serialize = false)
    private MultipartFile file;

    /**
     * 0待晋级，1晋级
     */
    private Integer resultType;
    /**
     * 赛点ID
     */
    private Long contestExtendId;
    /**
     * 领取方式  现场或者邮寄   0-现场  1-邮寄
     */
    private Integer  payment;

    /**
     * 赛事类型
     */
    private Integer  contestType;

    /**
     * 组别名
     */
    private String registrationGroupName;

    /**
     * 组别id
     */
    private Long registrationGroupId;
    /**
     * 组别下面的类别名
     */
    private String registrationGroupTypeName;
    /**
     * 组别下面的id
     */
    private Long registrationGroupTypeId;
    /**
     * 当前时间的年月日
     */
    private String  nowDate;
    /**
     * 活动大数据统计入参
     */
    @JsonFormat(pattern = "yyyy-MM", timezone = "GMT+8")
    private Date activityDate;
    /**
     * 学期id
     */
    private Long semesterId;

    /**
     * 专业id
     */
    private Long zyId;
    /**
     * 学期id数组
     */
    private List<Long> semesterIds;

    private Long positionId;

    private Long activityId;
    /**
     * 0-待签到  1-已签到
     */
    private Integer  isAttendance;
    /**
     * 课程id
     */
    private Long  courseId;

    private Integer splx;//1-考级商品 2-教辅商品 3-其它商品
}
