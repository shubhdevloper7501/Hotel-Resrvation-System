package CodeAlpha.Hotel.Resesrvation.System.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;

@Entity
public class Reservation {
	
	
	
	    
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY) 
	    private Long id;

	    private LocalDate checkInDate;
	    private LocalDate checkOutDate;
	    private double totalAmount;  
	    private String status;      

	    @ManyToOne
	    @JoinColumn(name = "user_id", nullable = false)
	    private User user;

	    @ManyToOne
	    @JoinColumn(name = "room_id", nullable = false)
	    private Room room;

	    // Getters and Setters

	    public Long getId() {
	        return id;
	    }

	    public void setId(Long id) {
	        this.id = id;
	    }

	    public LocalDate getCheckInDate() {
	        return checkInDate;
	    }

	    public void setCheckInDate(LocalDate checkInDate) {
	        this.checkInDate = checkInDate;
	    }

	    public LocalDate getCheckOutDate() {
	        return checkOutDate;
	    }

	    public void setCheckOutDate(LocalDate checkOutDate) {
	        this.checkOutDate = checkOutDate;
	    }

	    public double getTotalAmount() {
	        return totalAmount;
	    }

	    public void setTotalAmount(double totalAmount) {
	        this.totalAmount = totalAmount;
	    }

	    public String getStatus() {
	        return status;
	    }

	    public void setStatus(String status) {
	        this.status = status;
	    }

	    public User getUser() {
	        return user;
	    }

	    public void setUser(User user) {
	        this.user = user;
	    }

	    public Room getRoom() {
	        return room;
	    }

	    public void setRoom(Room room) {
	        this.room = room;
	    }
    
    
}
