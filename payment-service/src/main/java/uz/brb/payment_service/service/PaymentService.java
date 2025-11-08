package uz.brb.payment_service.service;

import uz.brb.payment_service.dto.request.PaymentRequest;
import uz.brb.payment_service.dto.response.Response;

public interface PaymentService {
    Response<?> create(PaymentRequest paymentRequest);

    Response<?> get(Long id);

    Response<?> getAll();

    Response<?> update(PaymentRequest paymentRequest, Long id);

    Response<?> delete(Long id);
}
