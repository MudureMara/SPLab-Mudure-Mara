
package ro.movemate.movemate.proxy;

import java.io.IOException;
import java.io.InputStream;

import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;

public class RealItemImage implements ItemImage {

    private final ResourceLoader resourceLoader;
    private final String imagePath;

    public RealItemImage(
            ResourceLoader resourceLoader,
            String imagePath
    ) {
        this.resourceLoader = resourceLoader;
        this.imagePath = imagePath;
    }

    @Override
    public byte[] getImage() {

        try {
            Resource resource =
                    resourceLoader.getResource(imagePath);

            try (InputStream inputStream = resource.getInputStream()) {
                return inputStream.readAllBytes();
            }

        } catch (IOException exception) {
            throw new IllegalStateException(
                    "Could not load item image: " + imagePath,
                    exception
            );
        }
    }
}
