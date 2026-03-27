package CodeAlpha.Hotel.Resesrvation.System.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import CodeAlpha.Hotel.Resesrvation.System.entity.Reservation;
import CodeAlpha.Hotel.Resesrvation.System.service.ReservationService;

@RestController
@RequestMapping("/reservations")
public class ReservationController {
	
	@Autowired
	ReservationService  reservationService;
	
	@PostMapping("/createreservation/{userId}/{roomId}")
    public Reservation createReservation( @PathVariable Long userId, @PathVariable Long roomId,  @RequestBody Reservation reservation)
      {
        return reservationService.createReservation(userId, roomId, reservation);
    }

    @GetMapping("/reservationbyid/{id}")
    public Reservation getReservationById(@PathVariable Long id) {
        return reservationService.getReservationById(id);
    }

    @GetMapping("/allreservation")
    public List<Reservation> getAllReservations() {
        return reservationService.getAllReservations();
    }

    @DeleteMapping("/reservationdelete/{id}")
    public String deleteReservation(@PathVariable Long id) {
        reservationService.deleteReservation(id);
        return "Reservation deleted successfully.";
    }
	
}
