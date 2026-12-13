package com.quickq.repository;
import com.quickq.entity.QueueToken;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
public interface QueueTokenRepository extends JpaRepository<QueueToken,Long> {
 List<QueueToken> findByUserIdOrderByBookingTimeDesc(Long userId);
 List<QueueToken> findByServiceIdAndStatusOrderByBookingTimeAsc(Long serviceId,String status);
 List<QueueToken> findByStatus(String status);
 Optional<QueueToken> findFirstByServiceIdAndStatusOrderByBookingTimeAsc(Long serviceId,String status);
 @Query("select count(t) from QueueToken t where t.service.id=:sid and t.status in ('WAITING','CALLED') and t.bookingTime < :when")
 long countAhead(@Param("sid") Long serviceId,@Param("when") java.time.LocalDateTime when);
 long countByStatusAndBookingTimeBetween(String status, java.time.LocalDateTime start, java.time.LocalDateTime end);
 List<QueueToken> findByBookingTimeBetweenOrderByBookingTimeDesc(java.time.LocalDateTime start, java.time.LocalDateTime end);
}
