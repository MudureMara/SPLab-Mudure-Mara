
package ro.movemate.movemate.controller.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import ro.movemate.movemate.model.Box;
import ro.movemate.movemate.model.Priority;
import ro.movemate.movemate.service.BoxService;

@Controller
public class BoxWebController {

    private final BoxService boxService;

    public BoxWebController(BoxService boxService) {
        this.boxService = boxService;
    }

    @PostMapping("/boxes")
    public String createBox(
            @RequestParam String name,
            @RequestParam String description,
            @RequestParam Long roomId,
            @RequestParam Priority priority) {

        Box box = new Box();
        box.setName(name);
        box.setDescription(description);
        box.setPriority(priority);

        boxService.createForRoom(roomId, box);

        return "redirect:/";
    }
}
