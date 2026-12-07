
package ro.movemate.movemate.command;

import jakarta.persistence.EntityNotFoundException;

import ro.movemate.movemate.model.Box;
import ro.movemate.movemate.persistence.BoxRepository;

public class SetBoxUnpackedCommand implements MoveCommand {

    private final BoxRepository boxRepository;
    private final Long boxId;
    private final boolean unpacked;

    public SetBoxUnpackedCommand(
            BoxRepository boxRepository,
            Long boxId,
            boolean unpacked
    ) {
        this.boxRepository = boxRepository;
        this.boxId = boxId;
        this.unpacked = unpacked;
    }

    @Override
    public void execute() {

        Box box = boxRepository.findById(boxId)
                .orElseThrow(() ->
                        new EntityNotFoundException("Box not found"));

        box.setUnpacked(unpacked);

        boxRepository.save(box);
    }
}
