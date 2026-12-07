
package ro.movemate.movemate.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import ro.movemate.movemate.visitor.MoveTreeVisitor;
import ro.movemate.movemate.composite.MoveTreeComponent;
import java.util.List;
@Entity
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Item implements MoveTreeComponent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String description;

    private int quantity;

    private double estimatedValue;

    private boolean fragile;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "box_id")
    @JsonIgnore
    private Box box;

    public Item() {
    }

    public Item(String name, String description,
                int quantity, double estimatedValue,
                boolean fragile) {
        this.name = name;
        this.description = description;
        this.quantity = quantity;
        this.estimatedValue = estimatedValue;
        this.fragile = fragile;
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

    public int getQuantity() {
        return quantity;
    }

    public double getEstimatedValue() {
        return estimatedValue;
    }

    public boolean isFragile() {
        return fragile;
    }

    @JsonIgnore
    public Box getBox() {
        return box;
    }

    public void setBox(Box box) {
        this.box = box;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setEstimatedValue(double estimatedValue) {
        this.estimatedValue = estimatedValue;
    }

    public void setFragile(boolean fragile) {
        this.fragile = fragile;
    }
    public void accept(MoveTreeVisitor visitor) {
        visitor.visit(this);
    }
    @Override
    @JsonIgnore
    public List<MoveTreeComponent> getChildren() {
        return List.of();
    }
}
