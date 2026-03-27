package com.admin.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Data
public class BatchStatusDTO {
    @NotEmpty(message = "商品ID列表不能为空")
    private List<String> ids;
    
    @NotNull(message = "状态不能为空")
    private String status;
}
