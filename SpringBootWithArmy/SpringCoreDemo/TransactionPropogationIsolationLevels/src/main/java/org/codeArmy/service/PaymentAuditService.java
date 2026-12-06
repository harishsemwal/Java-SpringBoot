package org.codeArmy.service;

import org.codeArmy.entity.Order;
import org.codeArmy.entity.PaymentAudit;
import org.codeArmy.repository.PaymentAuditRepostiory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PaymentAuditService {

    private final PaymentAuditRepostiory paymentAuditRepostiory;

    public PaymentAuditService(PaymentAuditRepostiory paymentAuditRepostiory) {
        this.paymentAuditRepostiory = paymentAuditRepostiory;
    }

    @Transactional(
            //propagation = Propagation.REQUIRED,
            propagation = Propagation.REQUIRES_NEW
//            isolation = Isolation.READ_COMMITTED
    )
    public void audit(Order order) {
        PaymentAudit paymentAudit = new PaymentAudit(order.getAmount(), order.getId(), true);
        paymentAuditRepostiory.save(paymentAudit);
        throw new RuntimeException("Exception Occurs");
    }
}
