
package ro.movemate.movemate.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import ro.movemate.movemate.model.Move;
import ro.movemate.movemate.service.MoveService;

import java.util.List;

@RestController
@RequestMapping("/api/moves")
public class MoveController {

    private final MoveService moveService;

    public MoveController(MoveService moveService) {
        this.moveService = moveService;
    }

    @GetMapping
    public List<Move> getAllMoves() {
        return moveService.findAll();
    }

    @GetMapping("/{id}")
    public Move getMoveById(@PathVariable Long id) {
        return moveService.findById(id);
    }

    @PostMapping
    public ResponseEntity<Move> createMove(@RequestBody Move move) {
        Move created = moveService.create(move);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public Move updateMove(@PathVariable Long id,
                           @RequestBody Move move) {
        return moveService.update(id, move);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMove(@PathVariable Long id) {
        moveService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
