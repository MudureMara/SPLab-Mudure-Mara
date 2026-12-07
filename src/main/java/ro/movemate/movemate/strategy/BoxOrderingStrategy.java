
package ro.movemate.movemate.strategy;

import ro.movemate.movemate.model.Box;

import java.util.List;

public interface BoxOrderingStrategy {

    String getName();

    List<Box> order(List<Box> boxes);
}
