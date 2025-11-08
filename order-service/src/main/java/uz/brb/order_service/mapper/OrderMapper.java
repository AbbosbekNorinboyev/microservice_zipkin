package uz.brb.order_service.mapper;

import org.springframework.stereotype.Component;
import uz.brb.order_service.dto.request.OrderRequest;
import uz.brb.order_service.dto.response.OrderResponse;
import uz.brb.order_service.entity.Order;

import java.util.ArrayList;
import java.util.List;

@Component
public class OrderMapper {
    public Order toEntity(OrderRequest orderRequest) {
        return Order.builder()
                .orderNumber(orderRequest.getOrderNumber())
                .totalAmount(orderRequest.getTotalAmount())
                .status(orderRequest.getStatus())
                .build();
    }

    public OrderResponse toResponse(Order order) {
        return OrderResponse.builder()
                .id(order.getId())
                .orderNumber(order.getOrderNumber())
                .totalAmount(order.getTotalAmount())
                .status(order.getStatus())
                .build();
    }

    public List<OrderResponse> responseList(List<Order> entities) {
        if (entities != null && !entities.isEmpty()) {
            return entities.stream().map(this::toResponse).toList();
        }
        return new ArrayList<>();
    }

    public void update(Order entity, OrderRequest request){
        if (request == null) {
            return;
        }
        if (request.getOrderNumber() != null && !request.getOrderNumber().trim().isEmpty()) {
            entity.setOrderNumber(request.getOrderNumber());
        }
        if (request.getTotalAmount() != null) {
            entity.setTotalAmount(request.getTotalAmount());
        }
        if (request.getStatus() != null) {
            entity.setStatus(request.getStatus());
        }
    }
}
