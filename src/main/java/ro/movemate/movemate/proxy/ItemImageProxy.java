
package ro.movemate.movemate.proxy;

import org.springframework.core.io.ResourceLoader;

public class ItemImageProxy implements ItemImage {

    private final ResourceLoader resourceLoader;
    private final String imagePath;

    private RealItemImage realImage;

    public ItemImageProxy(
            ResourceLoader resourceLoader,
            String imagePath
    ) {
        this.resourceLoader = resourceLoader;
        this.imagePath = imagePath;
    }

    @Override
    public byte[] getImage() {

        if (realImage == null) {
            System.out.println("Proxy: Loading image for the first time...");

            realImage = new RealItemImage(
                    resourceLoader,
                    imagePath
            );
        }

        return realImage.getImage();
    }
}
