
package ro.movemate.movemate.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
import ro.movemate.movemate.visitor.MoveTreeVisitor;
import ro.movemate.movemate.composite.MoveTreeComponent;

@Entity
@Table(name = "storage_box")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Box implements MoveTreeComponent{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String description;

    @Enumerated(EnumType.STRING)
    private Priority priority = Priority.MEDIUM;

    private boolean unpacked = false;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "room_id")
    @JsonIgnore
    private Room room;

    @OneToMany(
            mappedBy = "box",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<Item> items = new ArrayList<>();

    public Box() {
    }

    public Box(String name, String description, Priority priority) {
        this.name = name;
        this.description = description;
        this.priority = priority;
    }

    public void addItem(Item item) {
        items.add(item);
        item.setBox(this);
    }

    public void removeItem(Item item) {
        items.remove(item);
        item.setBox(null);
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

    public Priority getPriority() {
        return priority;
    }

    public boolean isUnpacked() {
        return unpacked;
    }

    @JsonIgnore
    public Room getRoom() {
        return room;
    }

    public List<Item> getItems() {
        return items;
    }

    public void setRoom(Room room) {
        this.room = room;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setPriority(Priority priority) {
        this.priority = priority;
    }

    public void setUnpacked(boolean unpacked) {
        this.unpacked = unpacked;
    }
    public void accept(MoveTreeVisitor visitor) {
        visitor.visit(this);
    }
    @Override
    @JsonIgnore
    public List<Item> getChildren() {
        return items;
    }
}
