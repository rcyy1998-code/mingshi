package com.yq.ms.entity.jw;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;

import com.yq.ms.entity.common.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 教务-教委时间
 * </p>
 *
 * @author zh
 * @since 2024-07-22
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_jw_jwsj")
public class JwJwsj extends BaseEntity {

    private static final long serialVersionUID = 1L;

    private Long organizationId;

    /**
     * 开始日期
     */
    private String kssj;

    /**
     * 结束日期
     */
    private String jssj;

    /**
     * 状态：0-关闭  1-开启
     */
    private Integer zt;

    /**
     * 备注
     */
    private String remarks;


}
