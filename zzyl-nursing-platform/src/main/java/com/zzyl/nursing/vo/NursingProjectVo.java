package com.zzyl.nursing.vo;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class NursingProjectVo {
    /**
     * 项目名称
     */
    private String label;

    /**
     * 项目ID
     */
    private String value;
}
