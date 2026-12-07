
package ro.movemate.movemate.dto;

public record StatisticsResponse(
        int roomCount,
        int boxCount,
        int itemCount,
        int fragileItemCount,
        double totalEstimatedValue
) {
}
