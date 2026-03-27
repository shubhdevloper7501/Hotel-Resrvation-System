package CodeAlpha.Hotel.Resesrvation.System.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import CodeAlpha.Hotel.Resesrvation.System.entity.Payment;
import CodeAlpha.Hotel.Resesrvation.System.service.PaymentService;

@RestController
public class PaymentController {
	
	@Autowired
	PaymentService paymentService;

	
	 @PostMapping("/process/{reservationId}")
	    public Payment processPayment(@PathVariable Long reservationId, @RequestBody Payment payment) {
	        return paymentService.processPayment(reservationId, payment);
	    }

	    @GetMapping("/{id}")
	    public Payment getPaymentById(@PathVariable Long id) {
	        return paymentService.getPaymentById(id);
	    }
}
