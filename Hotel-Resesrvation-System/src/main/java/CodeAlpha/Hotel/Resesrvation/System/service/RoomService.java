package CodeAlpha.Hotel.Resesrvation.System.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import CodeAlpha.Hotel.Resesrvation.System.entity.Room;
import CodeAlpha.Hotel.Resesrvation.System.repository.RoomRepository;

@Service
public class RoomService {
	
	@Autowired
	RoomRepository roomRepository;


	public Room createRoom(Room room) {
		
		return roomRepository.save(room);
	}

	public List<Room> getAllRooms() {
		return roomRepository.findAll();
	}

	public Optional<Room> getRoomById(Long id) {
        return roomRepository.findById(id);
    }

	public Room updateRoom(Long id, Room roomDetails) {
        Room room = roomRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Room not found"));

        room.setType(roomDetails.getType());
        room.setPrice(roomDetails.getPrice());
        room.setAvailable(roomDetails.getAvailable());

        return roomRepository.save(room);
    }
	
	 public String deleteRoom(Long id) {
	        roomRepository.deleteById(id);
	        return "Room deleted successfully!";
	    }
	
	

}
