
package ro.movemate.movemate.validation;

import ro.movemate.movemate.model.Item;

public abstract class ItemValidationHandler {

    private ItemValidationHandler next;

    public void setNext(ItemValidationHandler next) {
        this.next = next;
    }

    public void validate(Item item) {
        check(item);

        if (next != null) {
            next.validate(item);
        }
    }

    protected abstract void check(Item item);
}
