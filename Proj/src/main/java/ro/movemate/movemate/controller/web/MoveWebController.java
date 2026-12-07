
package ro.movemate.movemate.controller.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import ro.movemate.movemate.model.Move;
import ro.movemate.movemate.service.MoveService;

@Controller
public class MoveWebController {

    private final MoveService moveService;

    public MoveWebController(MoveService moveService) {
        this.moveService = moveService;
    }

    @PostMapping("/moves")
    public String createMove(@ModelAttribute Move move) {

        moveService.create(move);

        return "redirect:/";
    }
}
