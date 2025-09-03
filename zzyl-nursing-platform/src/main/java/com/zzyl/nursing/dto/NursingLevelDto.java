package com.zzyl.nursing.dto;

import com.zzyl.common.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * 护理等级DTO对象 nursing_level
 *
 * @author ruoyi
 * @date 2025-08-31
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel("护理等级DTO")
public class NursingLevelDto {
    private Integer id;

    /**
     * 等级名称
     */
    @Excel(name = "等级名称")
    @ApiModelProperty("等级名称")
    private String name;

    /**
     * 护理计划ID
     */
    @Excel(name = "护理计划ID")
    @ApiModelProperty("护理计划ID")
    private Integer lplanId;

    /**
     * 护理费用
     */
    @Excel(name = "护理费用")
    @ApiModelProperty("护理费用")
    private BigDecimal fee;

    /**
     * 状态（0：禁用，1：启用）
     */
    @Excel(name = "状态", readConverterExp = "0=：禁用，1：启用")
    @ApiModelProperty("状态（0：禁用，1：启用）")
    private Integer status;

    /**
     * 等级说明
     */
    @Excel(name = "等级说明")
    @ApiModelProperty("等级说明")
    private String description;


}
