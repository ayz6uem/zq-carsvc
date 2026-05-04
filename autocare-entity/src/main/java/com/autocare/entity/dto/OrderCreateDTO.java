package com.autocare.entity.dto;

import com.autocare.entity.enums.OrderType;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Schema(description = "创建工单DTO")
public class OrderCreateDTO {

    @NotNull(message = "车辆ID不能为空")
    @Schema(description = "车辆ID")
    private Long vehicleId;

    @NotNull(message = "门店ID不能为空")
    @Schema(description = "门店ID")
    private Long workshopId;

    @NotNull(message = "工单类型不能为空")
    @Schema(description = "工单类型")
    private OrderType type;

    @NotNull(message = "到店时间不能为空")
    @Schema(description = "到店时间")
    private LocalDateTime arrivalTime;

    @Schema(description = "客户描述")
    private String customerComplaint;

    @Schema(description = "服务项目列表")
    private List<OrderItemDTO> items;

    @Data
    public static class OrderItemDTO {
        @NotNull(message = "服务项目ID不能为空")
        private Long itemId;
        @NotNull(message = "数量不能为空")
        private Integer quantity;
    }
}
