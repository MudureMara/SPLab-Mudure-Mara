
package ro.movemate.movemate.service;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ro.movemate.movemate.model.Move;
import ro.movemate.movemate.persistence.MoveRepository;

import java.util.List;

@Service
@Transactional
public class MoveService {

    private final MoveRepository moveRepository;

    public MoveService(MoveRepository moveRepository) {
        this.moveRepository = moveRepository;
    }

    public Move create(Move move) {
        return moveRepository.save(move);
    }

    @Transactional(readOnly = true)
    public List<Move> findAll() {
        return moveRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Move findById(Long id) {
        return moveRepository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException(
                                "Mutarea cu ID-ul " + id + " nu exista"
                        ));
    }

    public Move update(Long id, Move updatedMove) {
        Move move = findById(id);

        move.setName(updatedMove.getName());
        move.setOldAddress(updatedMove.getOldAddress());
        move.setNewAddress(updatedMove.getNewAddress());
        move.setMoveDate(updatedMove.getMoveDate());

        return moveRepository.save(move);
    }

    public void delete(Long id) {
        Move move = findById(id);
        moveRepository.delete(move);
    }
}
