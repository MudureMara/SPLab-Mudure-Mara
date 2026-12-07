
package ro.movemate.movemate.service;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import ro.movemate.movemate.composite.MoveTreePrinter;
import ro.movemate.movemate.model.Move;
import ro.movemate.movemate.persistence.MoveRepository;

@Service
public class MoveTreeService {

    private final MoveRepository moveRepository;
    private final MoveTreePrinter treePrinter;

    public MoveTreeService(MoveRepository moveRepository) {
        this.moveRepository = moveRepository;
        this.treePrinter = new MoveTreePrinter();
    }

    @Transactional(readOnly = true)
    public String getTree(Long moveId) {

        Move move = moveRepository.findById(moveId)
                .orElseThrow(() ->
                        new EntityNotFoundException("Move not found"));

        return treePrinter.print(move);
    }
}
