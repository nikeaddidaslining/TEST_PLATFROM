package com.testplatform.controller;

import com.testplatform.dto.CraftBatchRequest;
import com.testplatform.dto.CraftBatchResult;
import com.testplatform.dto.OrderCraftResult;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * 工艺相关接口 - 供测试造数使用
 */
@RestController
@RequestMapping("/api/craft")
public class CraftController {

    /**
     * 批量新增工艺并发布建模到本地
     * 当前为占位实现，后续接入真实业务服务即可
     */
    @PostMapping("/batch-publish")
    public ResponseEntity<CraftBatchResult> batchPublish(@Valid @RequestBody CraftBatchRequest request) {
        // TODO: 调用实际业务：批量新增工艺 -> 发布建模 -> 落本地
        CraftBatchResult result = new CraftBatchResult();
        result.setSuccess(true);
        result.setMessage("批量工艺已提交，发布建模到本地成功（当前为演示接口）");
        result.setCount(request.getItems() != null ? request.getItems().size() : 0);
        return ResponseEntity.ok(result);
    }

    /**
     * 根据订单号获取该订单下某个工艺 ID（用于测试）
     */
    @GetMapping("/order/{orderId}/craft-id")
    public ResponseEntity<OrderCraftResult> getOrderCraftId(
            @PathVariable String orderId,
            @RequestParam(required = false) String craftCode) {
        // TODO: 调用实际业务查询订单关联工艺，返回工艺 ID
        OrderCraftResult result = new OrderCraftResult();
        result.setOrderId(orderId);
        result.setCraftId("CRAFT-" + orderId + "-DEMO");
        result.setCraftCode(craftCode != null ? craftCode : "");
        result.setMessage("当前为演示数据，请接入真实查询后替换");
        return ResponseEntity.ok(result);
    }
}
