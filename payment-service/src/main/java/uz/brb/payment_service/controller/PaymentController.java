package uz.brb.payment_service.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import uz.brb.payment_service.dto.request.PaymentRequest;
import uz.brb.payment_service.dto.response.Response;
import uz.brb.payment_service.service.PaymentService;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {
    private final PaymentService paymentService;

    @PostMapping("/create")
    public Response<?> create(@RequestBody PaymentRequest paymentRequest) {
        return paymentService.create(paymentRequest);
    }

    @GetMapping("/get")
    public Response<?> get(@RequestParam Long id) {
        return paymentService.get(id);
    }

    @GetMapping("/getAll")
    public Response<?> getAll() {
        return paymentService.getAll();
    }

    @PutMapping("/update")
    public Response<?> update(@RequestBody PaymentRequest paymentRequest,
                              @RequestParam Long id) {
        return paymentService.update(paymentRequest, id);
    }

    @DeleteMapping("/delete")
    public Response<?> delete(@RequestParam Long id) {
        return paymentService.delete(id);
    }
}
