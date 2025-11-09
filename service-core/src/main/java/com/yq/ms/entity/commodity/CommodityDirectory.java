package com.yq.ms.entity.commodity;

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
 * 商品-视频目录
 * </p>
 *
 * @author zh
 * @since 2024-07-11
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_commodity_directory")
public class CommodityDirectory  extends BaseEntity {

    private static final long serialVersionUID = 1L;


    private Long commodityId;

    /**
     * 序号
     */
    private Integer xh;

    /**
     * 名称
     */
    private String name;

    /**
     * 地址
     */
    private String url;


}
