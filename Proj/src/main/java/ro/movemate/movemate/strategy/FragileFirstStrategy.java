
package ro.movemate.movemate.strategy;

import org.springframework.stereotype.Component;
import ro.movemate.movemate.model.Box;

import java.util.Comparator;
import java.util.List;

@Component
public class FragileFirstStrategy implements BoxOrderingStrategy {

    @Override
    public String getName() {
        return "fragile";
    }

    @Override
    public List<Box> order(List<Box> boxes) {

        return boxes.stream()
                .sorted(
                        Comparator
                                .comparing(
                                        (Box box) -> box.getItems()
                                                .stream()
                                                .noneMatch(item -> item.isFragile())
                                )
                                .thenComparingInt(
                                        box -> box.getPriority().ordinal()
                                )
                )
                .toList();
    }
}
