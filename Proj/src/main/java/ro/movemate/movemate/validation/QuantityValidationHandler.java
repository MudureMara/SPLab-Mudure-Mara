
package ro.movemate.movemate.validation;

import org.springframework.stereotype.Component;
import ro.movemate.movemate.model.Item;

@Component
public class QuantityValidationHandler extends ItemValidationHandler {

    @Override
    protected void check(Item item) {

        if (item.getQuantity() <= 0) {
            throw new IllegalArgumentException(
                    "Item quantity must be greater than zero"
            );
        }
    }
}
