package CodeAlpha.Hotel.Resesrvation.System.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import CodeAlpha.Hotel.Resesrvation.System.entity.Payment;
import CodeAlpha.Hotel.Resesrvation.System.entity.Reservation;
import CodeAlpha.Hotel.Resesrvation.System.repository.PaymentRepository;
import CodeAlpha.Hotel.Resesrvation.System.repository.ReservationRepository;

@Service
public class PaymentService {
	
	@Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private ReservationRepository reservationRepository;

    public Payment processPayment(Long reservationId, Payment payment) {
        Optional<Reservation> reservation = reservationRepository.findById(reservationId);

        if (reservation.isPresent()) {
            payment.setReservation(reservation.get());
            return paymentRepository.save(payment);
        }
        return null;
    }

    public Payment getPaymentById(Long id) {
        return paymentRepository.findById(id).orElse(null);
    }
}
