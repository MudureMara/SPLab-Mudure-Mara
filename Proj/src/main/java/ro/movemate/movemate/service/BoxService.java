
package ro.movemate.movemate.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.persistence.EntityNotFoundException;

import ro.movemate.movemate.model.Box;
import ro.movemate.movemate.model.Room;
import ro.movemate.movemate.persistence.BoxRepository;
import ro.movemate.movemate.persistence.RoomRepository;
import ro.movemate.movemate.strategy.BoxOrderingStrategy;

import java.util.List;

@Service
@Transactional
public class BoxService {

    private final BoxRepository boxRepository;
    private final RoomRepository roomRepository;
    private final List<BoxOrderingStrategy> orderingStrategies;

    public BoxService(
            BoxRepository boxRepository,
            RoomRepository roomRepository,
            List<BoxOrderingStrategy> orderingStrategies
    ) {
        this.boxRepository = boxRepository;
        this.roomRepository = roomRepository;
        this.orderingStrategies = orderingStrategies;
    }

    public Box createForRoom(Long roomId, Box box) {

        Room room = roomRepository.findById(roomId)
                .orElseThrow(() ->
                        new EntityNotFoundException("Room not found"));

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
                        new EntityNotFoundException("Box not found"));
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

    @Transactional(readOnly = true)
    public List<Box> getRecommendedOrder(String strategyName) {

        BoxOrderingStrategy selectedStrategy =
                orderingStrategies.stream()
                        .filter(strategy ->
                                strategy.getName().equalsIgnoreCase(strategyName))
                        .findFirst()
                        .orElseThrow(() ->
                                new IllegalArgumentException(
                                        "Unknown strategy: " + strategyName
                                ));

        return selectedStrategy.order(boxRepository.findAll());
    }
}
