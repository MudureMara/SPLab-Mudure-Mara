
package ro.movemate.movemate.controller.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import ro.movemate.movemate.service.BoxCommandService;

@Controller
public class BoxUnpackingWebController {

    private final BoxCommandService boxCommandService;

    public BoxUnpackingWebController(BoxCommandService boxCommandService) {
        this.boxCommandService = boxCommandService;
    }

    @PostMapping("/boxes/{boxId}/unpacked")
    public String setUnpacked(
            @PathVariable Long boxId,
            @RequestParam boolean value) {

        boxCommandService.setBoxUnpacked(boxId, value);

        return "redirect:/";
    }
}
