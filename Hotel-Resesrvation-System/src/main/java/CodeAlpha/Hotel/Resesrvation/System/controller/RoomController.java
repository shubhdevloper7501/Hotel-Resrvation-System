package CodeAlpha.Hotel.Resesrvation.System.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import CodeAlpha.Hotel.Resesrvation.System.entity.Room;
import CodeAlpha.Hotel.Resesrvation.System.service.RoomService;

@RestController
public class RoomController {
	
	@Autowired
	RoomService roomService;
	
	
    @PostMapping("/createroom")
    public Room createRoom(@RequestBody Room room) {
        return roomService.createRoom(room);
    }

    
    @GetMapping("/getallroom")
    public List<Room> getAllRooms() {
        return roomService.getAllRooms();
    }

    
    @GetMapping("/getroombyid/{id}")
    public Optional<Room> getRoomById(@PathVariable Long id) {
        return roomService.getRoomById(id);
    }

    
    
    

    
    @PutMapping("/updateroom/{id}")
    public Room updateRoom(@PathVariable Long id, @RequestBody Room room) {
        return roomService.updateRoom(id, room);
    }

    
    @DeleteMapping("/deleteroom/{id}")
    public String deleteRoom(@PathVariable Long id) {
        return roomService.deleteRoom(id);
    }

}
