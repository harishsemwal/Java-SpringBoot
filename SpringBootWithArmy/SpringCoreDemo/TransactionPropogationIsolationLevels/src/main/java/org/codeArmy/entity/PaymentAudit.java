package org.codeArmy.entity;


import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;

@Entity
@Data
@Table(name = "paymentAudit")
public class PaymentAudit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private BigDecimal amount;

    private Long orderId;

    private Boolean success;

    public PaymentAudit(BigDecimal amount, Long orderId, Boolean success) {
        this.amount = amount;
        this.orderId = orderId;
        this.success = success;
    }
}
