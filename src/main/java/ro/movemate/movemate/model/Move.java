
package ro.movemate.movemate.model;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import ro.movemate.movemate.visitor.MoveTreeVisitor;
import com.fasterxml.jackson.annotation.JsonIgnore;
import ro.movemate.movemate.composite.MoveTreeComponent;

@Entity
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Move implements MoveTreeComponent{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String oldAddress;
    private String newAddress;
    private LocalDate moveDate;

    @OneToMany(
            mappedBy = "move",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<Room> rooms = new ArrayList<>();

    public Move() {
    }

    public Move(String name, String oldAddress,
                String newAddress, LocalDate moveDate) {
        this.name = name;
        this.oldAddress = oldAddress;
        this.newAddress = newAddress;
        this.moveDate = moveDate;
    }

    public void addRoom(Room room) {
        rooms.add(room);
        room.setMove(this);
    }

    public void removeRoom(Room room) {
        rooms.remove(room);
        room.setMove(null);
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getOldAddress() {
        return oldAddress;
    }

    public String getNewAddress() {
        return newAddress;
    }

    public LocalDate getMoveDate() {
        return moveDate;
    }

    public List<Room> getRooms() {
        return rooms;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setOldAddress(String oldAddress) {
        this.oldAddress = oldAddress;
    }

    public void setNewAddress(String newAddress) {
        this.newAddress = newAddress;
    }

    public void setMoveDate(LocalDate moveDate) {
        this.moveDate = moveDate;
    }
    public void accept(MoveTreeVisitor visitor) {
        visitor.visit(this);
    }
    @Override
    @JsonIgnore
    public List<Room> getChildren() {
        return rooms;
    }
}
