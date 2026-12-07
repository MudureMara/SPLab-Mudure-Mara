
package ro.movemate.movemate.visitor;

import ro.movemate.movemate.model.Move;
import ro.movemate.movemate.model.Room;
import ro.movemate.movemate.model.Box;
import ro.movemate.movemate.model.Item;

public interface MoveTreeVisitor {

    void visit(Move move);

    void visit(Room room);

    void visit(Box box);

    void visit(Item item);
}
