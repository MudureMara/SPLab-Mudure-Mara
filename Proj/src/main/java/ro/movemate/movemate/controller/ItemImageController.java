
package ro.movemate.movemate.controller;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ro.movemate.movemate.service.ItemImageService;

@RestController
@RequestMapping("/api/items")
public class ItemImageController {

    private final ItemImageService itemImageService;

    public ItemImageController(ItemImageService itemImageService) {
        this.itemImageService = itemImageService;
    }

    @GetMapping(value = "/image", produces = "image/svg+xml")
    public ResponseEntity<byte[]> getItemImage() {
        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType("image/svg+xml"))
                .body(itemImageService.getItemImage());
    }
}
