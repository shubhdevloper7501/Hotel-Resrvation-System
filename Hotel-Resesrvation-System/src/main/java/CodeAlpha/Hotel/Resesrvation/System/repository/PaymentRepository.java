package CodeAlpha.Hotel.Resesrvation.System.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import CodeAlpha.Hotel.Resesrvation.System.entity.Payment;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {

}
