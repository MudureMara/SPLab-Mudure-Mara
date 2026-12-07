
package ro.movemate.movemate.visitor;

import ro.movemate.movemate.model.Move;
import ro.movemate.movemate.model.Room;
import ro.movemate.movemate.model.Box;
import ro.movemate.movemate.model.Item;

public class StatisticsVisitor implements MoveTreeVisitor {

    private int roomCount = 0;
    private int boxCount = 0;
    private int itemCount = 0;
    private int fragileItemCount = 0;
    private double totalEstimatedValue = 0.0;

    @Override
    public void visit(Move move) {
        for (Room room : move.getRooms()) {
            room.accept(this);
        }
    }

    @Override
    public void visit(Room room) {
        roomCount++;

        for (Box box : room.getBoxes()) {
            box.accept(this);
        }
    }

    @Override
    public void visit(Box box) {
        boxCount++;

        for (Item item : box.getItems()) {
            item.accept(this);
        }
    }

    @Override
    public void visit(Item item) {
        itemCount++;

        if (item.isFragile()) {
            fragileItemCount++;
        }

        totalEstimatedValue +=
                item.getQuantity() * item.getEstimatedValue();
    }

    public int getRoomCount() {
        return roomCount;
    }

    public int getBoxCount() {
        return boxCount;
    }

    public int getItemCount() {
        return itemCount;
    }

    public int getFragileItemCount() {
        return fragileItemCount;
    }

    public double getTotalEstimatedValue() {
        return totalEstimatedValue;
    }
}
