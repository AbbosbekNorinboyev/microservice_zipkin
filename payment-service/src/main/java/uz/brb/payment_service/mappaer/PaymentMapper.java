package uz.brb.payment_service.mappaer;

import org.springframework.stereotype.Component;
import uz.brb.payment_service.dto.request.PaymentRequest;
import uz.brb.payment_service.dto.response.PaymentResponse;
import uz.brb.payment_service.entity.Payment;

import java.util.ArrayList;
import java.util.List;

@Component
public class PaymentMapper {
    public Payment toEntity(PaymentRequest request) {
        return Payment.builder()
                .paymentId(request.getPaymentId())
                .amount(request.getAmount())
                .status(request.getStatus())
                .paymentMethod(request.getPaymentMethod())
                .build();
    }

    public PaymentResponse toResponse(Payment entity) {
        return PaymentResponse.builder()
                .id(entity.getId())
                .paymentId(entity.getPaymentId())
                .amount(entity.getAmount())
                .status(entity.getStatus())
                .paymentMethod(entity.getPaymentMethod())
                .build();
    }

    public List<PaymentResponse> responseList(List<Payment> entities) {
        if (entities != null && !entities.isEmpty()) {
            return entities.stream().map(this::toResponse).toList();
        }
        return new ArrayList<>();
    }

    public void update(Payment entity, PaymentRequest request) {
        if (request == null) {
            return;
        }
        if (request.getAmount() != null) {
            entity.setAmount(request.getAmount());
        }
        if (request.getStatus() != null) {
            entity.setStatus(request.getStatus());
        }
    }
}
