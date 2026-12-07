
package ro.movemate.movemate.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
import ro.movemate.movemate.visitor.MoveTreeVisitor;
import com.fasterxml.jackson.annotation.JsonIgnore;
import ro.movemate.movemate.composite.MoveTreeComponent;

@Entity
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Room implements MoveTreeComponent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String description;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "move_id")
    private Move move;

    @OneToMany(
            mappedBy = "room",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<Box> boxes = new ArrayList<>();

    public Room() {
    }

    public Room(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public void addBox(Box box) {
        boxes.add(box);
        box.setRoom(this);
    }

    public void removeBox(Box box) {
        boxes.remove(box);
        box.setRoom(null);
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    @JsonIgnore
    public Move getMove() {
        return move;
    }

    public List<Box> getBoxes() {
        return boxes;
    }

    public void setMove(Move move) {
        this.move = move;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDescription(String description) {
        this.description = description;
    }
    public void accept(MoveTreeVisitor visitor) {
        visitor.visit(this);
    }
    @Override
    @JsonIgnore
    public List<Box> getChildren() {
        return boxes;
    }
}
