
package ro.movemate.movemate.strategy;

import org.springframework.stereotype.Component;
import ro.movemate.movemate.model.Box;

import java.util.Comparator;
import java.util.List;

@Component
public class PriorityOrderingStrategy implements BoxOrderingStrategy {

    @Override
    public String getName() {
        return "priority";
    }

    @Override
    public List<Box> order(List<Box> boxes) {

        return boxes.stream()
                .sorted(Comparator.comparingInt(
                        box -> box.getPriority().ordinal()
                ))
                .toList();
    }
}
