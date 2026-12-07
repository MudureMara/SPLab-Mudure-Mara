
package ro.movemate.movemate.controller.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import ro.movemate.movemate.model.Item;
import ro.movemate.movemate.service.ItemService;

@Controller
public class ItemWebController {

    private final ItemService itemService;

    public ItemWebController(ItemService itemService) {
        this.itemService = itemService;
    }

    @PostMapping("/items")
    public String createItem(
            @RequestParam String name,
            @RequestParam String description,
            @RequestParam int quantity,
            @RequestParam double estimatedValue,
            @RequestParam(defaultValue = "false") boolean fragile,
            @RequestParam Long boxId) {

        Item item = new Item();

        item.setName(name);
        item.setDescription(description);
        item.setQuantity(quantity);
        item.setEstimatedValue(estimatedValue);
        item.setFragile(fragile);

        itemService.createForBox(boxId, item);

        return "redirect:/";
    }
}
