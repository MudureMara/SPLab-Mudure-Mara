
package ro.movemate.movemate.composite;

import org.springframework.stereotype.Component;

public class MoveTreePrinter {

    public String print(MoveTreeComponent component) {
        StringBuilder result = new StringBuilder();
        appendComponent(component, result, 0);
        return result.toString();
    }

    private void appendComponent(
            MoveTreeComponent component,
            StringBuilder result,
            int level
    ) {
        result.append("  ".repeat(level))
                .append("- ")
                .append(component.getName())
                .append("\n");

        for (MoveTreeComponent child : component.getChildren()) {
            appendComponent(child, result, level + 1);
        }
    }
}
