
package ro.movemate.movemate.validation;

import org.springframework.stereotype.Component;
import ro.movemate.movemate.model.Item;

@Component
public class ItemValidationChain {

    private final ItemValidationHandler firstHandler;

    public ItemValidationChain(
            NameValidationHandler nameHandler,
            QuantityValidationHandler quantityHandler,
            ValueValidationHandler valueHandler
    ) {
        nameHandler.setNext(quantityHandler);
        quantityHandler.setNext(valueHandler);

        this.firstHandler = nameHandler;
    }

    public void validate(Item item) {
        firstHandler.validate(item);
    }
}
