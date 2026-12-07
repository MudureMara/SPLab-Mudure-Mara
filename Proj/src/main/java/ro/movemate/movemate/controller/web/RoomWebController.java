
package ro.movemate.movemate.controller.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ro.movemate.movemate.model.Room;
import ro.movemate.movemate.service.RoomService;

@Controller
public class RoomWebController {

    private final RoomService roomService;

    public RoomWebController(RoomService roomService) {
        this.roomService = roomService;
    }

    @PostMapping("/rooms")
    public String createRoom(
            @RequestParam String name,
            @RequestParam String description,
            @RequestParam Long moveId) {

        Room room = new Room();
        room.setName(name);
        room.setDescription(description);

        roomService.createForMove(moveId, room);

        return "redirect:/";
    }
}
