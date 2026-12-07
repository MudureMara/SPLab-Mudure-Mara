
package ro.movemate.movemate.composite;

import java.util.List;

public interface MoveTreeComponent {

    String getName();

    List<? extends MoveTreeComponent> getChildren();
}
