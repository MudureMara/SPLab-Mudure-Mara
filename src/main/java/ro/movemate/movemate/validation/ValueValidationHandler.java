
package ro.movemate.movemate.validation;

import org.springframework.stereotype.Component;
import ro.movemate.movemate.model.Item;

@Component
public class ValueValidationHandler extends ItemValidationHandler {

    @Override
    protected void check(Item item) {

        if (item.getEstimatedValue() < 0) {
            throw new IllegalArgumentException(
                    "Item estimated value cannot be negative"
            );
        }
    }
}
