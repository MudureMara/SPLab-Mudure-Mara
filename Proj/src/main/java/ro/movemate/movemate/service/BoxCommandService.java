
package ro.movemate.movemate.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.persistence.EntityNotFoundException;

import ro.movemate.movemate.command.SetBoxUnpackedCommand;
import ro.movemate.movemate.model.Box;
import ro.movemate.movemate.persistence.BoxRepository;

@Service
public class BoxCommandService {

    private final BoxRepository boxRepository;

    public BoxCommandService(BoxRepository boxRepository) {
        this.boxRepository = boxRepository;
    }

    @Transactional
    public void setBoxUnpacked(Long boxId, boolean unpacked) {

        if (!boxRepository.existsById(boxId)) {
            throw new EntityNotFoundException("Box not found");
        }

        SetBoxUnpackedCommand command =
                new SetBoxUnpackedCommand(
                        boxRepository,
                        boxId,
                        unpacked
                );

        command.execute();
    }

    @Transactional(readOnly = true)
    public Box getBox(Long boxId) {
        return boxRepository.findById(boxId)
                .orElseThrow(() ->
                        new EntityNotFoundException("Box not found"));
    }
}
