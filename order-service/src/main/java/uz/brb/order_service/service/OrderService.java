package uz.brb.order_service.service;

import uz.brb.order_service.dto.request.OrderRequest;
import uz.brb.order_service.dto.response.Response;

public interface OrderService {
    Response<?> create(OrderRequest orderRequest);

    Response<?> get(Long id);

    Response<?> getAll();

    Response<?> update(OrderRequest orderRequest, Long id);

    Response<?> delete(Long id);
}
