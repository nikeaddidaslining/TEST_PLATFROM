package com.testplatform.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.util.List;

@Data
public class CraftBatchRequest {

    /** 批量工艺项，每项可包含工艺编码、名称等 */
    @Valid
    @NotEmpty(message = "至少需要一条工艺数据")
    private List<CraftItem> items;

    @Data
    public static class CraftItem {
        private String craftCode;
        private String craftName;
        private String remark;
    }
}
