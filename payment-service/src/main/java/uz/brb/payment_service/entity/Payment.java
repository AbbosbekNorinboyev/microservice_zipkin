package uz.brb.payment_service.entity;

import jakarta.persistence.*;
import lombok.*;
import uz.brb.payment_service.enums.PaymentStatus;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
@Builder
@Entity
@Table(name = "payment")
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String paymentId;   // Unikal to‘lov raqami (masalan, PAY-20251014-001)
    private Long orderId;       // Qaysi buyurtmaga tegishli
    private Double amount;      // To‘langan summa

    @Enumerated(EnumType.STRING)
    private PaymentStatus status; // SUCCESS, FAILED, PENDING

    private String paymentMethod; // Karta, PayPal, Click, Payme...
}
