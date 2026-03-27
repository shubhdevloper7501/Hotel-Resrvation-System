package CodeAlpha.Hotel.Resesrvation.System.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import CodeAlpha.Hotel.Resesrvation.System.entity.Reservation;
import CodeAlpha.Hotel.Resesrvation.System.entity.Room;
import CodeAlpha.Hotel.Resesrvation.System.entity.User;
import CodeAlpha.Hotel.Resesrvation.System.repository.ReservationRepository;
import CodeAlpha.Hotel.Resesrvation.System.repository.RoomRepository;
import CodeAlpha.Hotel.Resesrvation.System.repository.UserRepository;
import jakarta.transaction.Transactional;

@Service
public class ReservationService {
	
	
	    @Autowired
	    private ReservationRepository reservationRepository;

	    @Autowired
	    private UserRepository userRepository;

	    @Autowired
	    private RoomRepository roomRepository;

	    @Transactional
	    public Reservation createReservation(Long userId, Long roomId, Reservation reservation) {
	        Optional<User> user = userRepository.findById(userId);
	        Optional<Room> room = roomRepository.findById(roomId);

	        if (!user.isPresent()) {
	            throw new RuntimeException("User not found with ID: " + userId);
	        }

	        if (!room.isPresent()) {
	            throw new RuntimeException("Room not found with ID: " + roomId);
	        }

	        if (!room.get().getAvailable()) {
	            throw new RuntimeException("Room is not available for booking.");
	        }

	        // Set user and room
	        reservation.setUser(user.get());
	        reservation.setRoom(room.get());

	        // Set room as unavailable
	        room.get().setAvailable(false);
	        roomRepository.save(room.get());

	        // Save reservation
	        return reservationRepository.save(reservation);
	    }


    public Reservation getReservationById(Long id) {
        return reservationRepository.findById(id).orElse(null);
    }

    public List<Reservation> getAllReservations() {
        return reservationRepository.findAll();
    }

    public void deleteReservation(Long id) {
        reservationRepository.deleteById(id);
    }
	
}
