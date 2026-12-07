
package ro.movemate.movemate.controller;

import org.springframework.web.bind.annotation.*;

import ro.movemate.movemate.dto.BoxStatusResponse;
import ro.movemate.movemate.model.Box;
import ro.movemate.movemate.service.BoxCommandService;

@RestController
@RequestMapping("/api/boxes")
public class BoxCommandController {

    private final BoxCommandService boxCommandService;

    public BoxCommandController(BoxCommandService boxCommandService) {
        this.boxCommandService = boxCommandService;
    }

    @PatchMapping("/{boxId}/unpacked")
    public BoxStatusResponse setUnpacked(
            @PathVariable Long boxId,
            @RequestParam boolean value
    ) {

        boxCommandService.setBoxUnpacked(boxId, value);

        Box box = boxCommandService.getBox(boxId);

        return new BoxStatusResponse(
                box.getId(),
                box.getName(),
                box.isUnpacked()
        );
    }
}
