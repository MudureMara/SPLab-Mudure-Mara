
package ro.movemate.movemate.service;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ro.movemate.movemate.model.Box;
import ro.movemate.movemate.model.Room;
import ro.movemate.movemate.persistence.BoxRepository;
import ro.movemate.movemate.persistence.RoomRepository;

import java.util.List;

@Service
@Transactional
public class BoxService {

    private final BoxRepository boxRepository;
    private final RoomRepository roomRepository;

    public BoxService(BoxRepository boxRepository,
                      RoomRepository roomRepository) {
        this.boxRepository = boxRepository;
        this.roomRepository = roomRepository;
    }

    public Box createForRoom(Long roomId, Box box) {
        Room room = roomRepository.findById(roomId)
                .orElseThrow(() ->
                        new EntityNotFoundException(
                                "Camera nu exista: " + roomId
                        ));

        room.addBox(box);
        return boxRepository.save(box);
    }

    @Transactional(readOnly = true)
    public List<Box> findAll() {
        return boxRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Box findById(Long id) {
        return boxRepository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException(
                                "Cutia nu exista: " + id
                        ));
    }

    public Box update(Long id, Box updatedBox) {
        Box box = findById(id);

        box.setName(updatedBox.getName());
        box.setDescription(updatedBox.getDescription());
        box.setPriority(updatedBox.getPriority());
        box.setUnpacked(updatedBox.isUnpacked());

        return boxRepository.save(box);
    }

    public void delete(Long id) {
        Box box = findById(id);
        boxRepository.delete(box);
    }
}
