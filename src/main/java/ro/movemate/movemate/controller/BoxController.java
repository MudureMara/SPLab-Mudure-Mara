
package ro.movemate.movemate.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import ro.movemate.movemate.model.Box;
import ro.movemate.movemate.service.BoxService;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@RestController
@RequestMapping("/api/boxes")
public class BoxController {

    private final BoxService boxService;

    public BoxController(BoxService boxService) {
        this.boxService = boxService;
    }

    @GetMapping
    public List<Box> getAllBoxes() {
        return boxService.findAll();
    }

    @GetMapping("/{id}")
    public Box getBoxById(@PathVariable Long id) {
        return boxService.findById(id);
    }

    @PostMapping("/room/{roomId}")
    public ResponseEntity<Box> createBox(
            @PathVariable Long roomId,
            @RequestBody Box box) {

        Box created = boxService.createForRoom(roomId, box);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public Box updateBox(@PathVariable Long id,
                         @RequestBody Box box) {
        return boxService.update(id, box);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBox(@PathVariable Long id) {
        boxService.delete(id);
        return ResponseEntity.noContent().build();
    }
    @GetMapping("/recommended-order")
    public List<Box> getRecommendedOrder(
            @RequestParam(defaultValue = "priority") String strategy
    ) {
        return boxService.getRecommendedOrder(strategy);
    }
}
