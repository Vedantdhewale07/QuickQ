package com.quickq.repository;
import com.quickq.entity.BankService;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.List;
public interface BankServiceRepository extends JpaRepository<BankService,Long> {
 Optional<BankService> findByServiceCode(String code);
 boolean existsByServiceCode(String code);
 List<BankService> findByStatus(String status);
}
