package uz.brb.order_service.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import uz.brb.order_service.dto.request.OrderRequest;
import uz.brb.order_service.dto.response.Response;
import uz.brb.order_service.service.OrderService;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {
    private final OrderService orderService;

    @PostMapping("/create")
    public Response<?> create(@RequestBody OrderRequest orderRequest) {
        return orderService.create(orderRequest);
    }

    @GetMapping("/get")
    public Response<?> get(@RequestParam Long id) {
        return orderService.get(id);
    }

    @GetMapping("/getAll")
    public Response<?> getAll() {
        return orderService.getAll();
    }

    @PutMapping("/update")
    public Response<?> update(@RequestBody OrderRequest orderRequest,
                              @RequestParam Long id) {
        return orderService.update(orderRequest, id);
    }

    @DeleteMapping("/delete")
    public Response<?> delete(@RequestParam Long id) {
        return orderService.delete(id);
    }
}
