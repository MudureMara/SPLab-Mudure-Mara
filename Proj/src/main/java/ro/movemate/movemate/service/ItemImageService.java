
package ro.movemate.movemate.service;

import org.springframework.core.io.ResourceLoader;
import org.springframework.stereotype.Service;
import ro.movemate.movemate.proxy.ItemImage;
import ro.movemate.movemate.proxy.ItemImageProxy;

@Service
public class ItemImageService {

    private final ItemImage itemImage;

    public ItemImageService(ResourceLoader resourceLoader) {
        this.itemImage = new ItemImageProxy(
                resourceLoader,
                "classpath:static/images/item-placeholder.svg"
        );
    }

    public byte[] getItemImage() {
        return itemImage.getImage();
    }
}
