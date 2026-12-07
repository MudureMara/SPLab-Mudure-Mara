
package ro.movemate.movemate.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import ro.movemate.movemate.service.MoveTreeService;

@RestController
@RequestMapping("/api/moves")
public class MoveTreeController {

    private final MoveTreeService moveTreeService;

    public MoveTreeController(MoveTreeService moveTreeService) {
        this.moveTreeService = moveTreeService;
    }

    @GetMapping("/{moveId}/tree")
    public String getMoveTree(@PathVariable Long moveId) {
        return moveTreeService.getTree(moveId);
    }
}
