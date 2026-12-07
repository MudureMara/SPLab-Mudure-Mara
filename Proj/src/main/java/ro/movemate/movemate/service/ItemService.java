
package ro.movemate.movemate.service;

import jakarta.persistence.EntityNotFoundException;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import ro.movemate.movemate.model.Box;
import ro.movemate.movemate.model.Item;
import ro.movemate.movemate.persistence.BoxRepository;
import ro.movemate.movemate.persistence.ItemRepository;
import ro.movemate.movemate.validation.ItemValidationChain;

import java.util.List;

@Service
@Transactional
public class ItemService {

    private final ItemRepository itemRepository;
    private final BoxRepository boxRepository;
    private final ItemValidationChain validationChain;

    public ItemService(
            ItemRepository itemRepository,
            BoxRepository boxRepository,
            ItemValidationChain validationChain
    ) {
        this.itemRepository = itemRepository;
        this.boxRepository = boxRepository;
        this.validationChain = validationChain;
    }

    public Item createForBox(Long boxId, Item item) {

        validationChain.validate(item);

        Box box = boxRepository.findById(boxId)
                .orElseThrow(() ->
                        new EntityNotFoundException("Box not found"));

        box.addItem(item);

        return itemRepository.save(item);
    }

    @Transactional(readOnly = true)
    public List<Item> findAll() {
        return itemRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Item findById(Long id) {
        return itemRepository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException("Item not found"));
    }

    public Item update(Long id, Item updatedItem) {

        validationChain.validate(updatedItem);

        Item item = findById(id);

        item.setName(updatedItem.getName());
        item.setDescription(updatedItem.getDescription());
        item.setQuantity(updatedItem.getQuantity());
        item.setEstimatedValue(updatedItem.getEstimatedValue());
        item.setFragile(updatedItem.isFragile());

        return itemRepository.save(item);
    }

    public void delete(Long id) {

        Item item = findById(id);
        itemRepository.delete(item);
    }
}
