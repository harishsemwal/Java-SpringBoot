package org.codeArmy.repository;

import org.codeArmy.entity.PaymentAudit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PaymentAuditRepostiory extends JpaRepository<PaymentAudit, Long> {
}
