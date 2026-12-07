
package ro.movemate.movemate.service;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ro.movemate.movemate.model.Move;
import ro.movemate.movemate.model.Room;
import ro.movemate.movemate.persistence.MoveRepository;
import ro.movemate.movemate.persistence.RoomRepository;

import java.util.List;

@Service
@Transactional
public class RoomService {

    private final RoomRepository roomRepository;
    private final MoveRepository moveRepository;

    public RoomService(RoomRepository roomRepository,
                       MoveRepository moveRepository) {
        this.roomRepository = roomRepository;
        this.moveRepository = moveRepository;
    }

    public Room createForMove(Long moveId, Room room) {
        Move move = moveRepository.findById(moveId)
                .orElseThrow(() ->
                        new EntityNotFoundException(
                                "Mutarea nu exista: " + moveId
                        ));

        move.addRoom(room);
        return roomRepository.save(room);
    }

    @Transactional(readOnly = true)
    public List<Room> findAll() {
        return roomRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Room findById(Long id) {
        return roomRepository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException(
                                "Camera nu exista: " + id
                        ));
    }

    public Room update(Long id, Room updatedRoom) {
        Room room = findById(id);

        room.setName(updatedRoom.getName());
        room.setDescription(updatedRoom.getDescription());

        return roomRepository.save(room);
    }

    public void delete(Long id) {
        Room room = findById(id);
        roomRepository.delete(room);
    }
}
