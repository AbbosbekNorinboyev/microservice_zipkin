package uz.brb.order_service.entity;

import jakarta.persistence.*;
import lombok.*;
import uz.brb.order_service.enums.OrderStatus;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
@Builder
@Entity
@Table(name = "orders")
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String orderNumber; // Unikal buyurtma raqami (masalan, ORD-20251014-001)
    private Double totalAmount; // Umumiy summa

    @Enumerated(EnumType.STRING)
    private OrderStatus status; // PENDING, PAID, CANCELLED
}
