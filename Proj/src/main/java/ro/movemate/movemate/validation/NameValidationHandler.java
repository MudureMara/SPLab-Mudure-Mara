
package ro.movemate.movemate.validation;

import org.springframework.stereotype.Component;
import ro.movemate.movemate.model.Item;

@Component
public class NameValidationHandler extends ItemValidationHandler {

    @Override
    protected void check(Item item) {

        if (item.getName() == null || item.getName().isBlank()) {
            throw new IllegalArgumentException(
                    "Item name cannot be empty"
            );
        }
    }
}
