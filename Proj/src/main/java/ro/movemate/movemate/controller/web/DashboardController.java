
package ro.movemate.movemate.controller.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import ro.movemate.movemate.service.MoveService;
import ro.movemate.movemate.service.RoomService;
import ro.movemate.movemate.service.BoxService;
import ro.movemate.movemate.service.ItemService;
import ro.movemate.movemate.service.StatisticsService;

@Controller
public class DashboardController {

    private final MoveService moveService;
    private final RoomService roomService;
    private final BoxService boxService;
    private final ItemService itemService;
    private final StatisticsService statisticsService;

    public DashboardController(
            MoveService moveService,
            RoomService roomService,
            BoxService boxService,
            ItemService itemService,
            StatisticsService statisticsService) {

        this.moveService = moveService;
        this.roomService = roomService;
        this.boxService = boxService;
        this.itemService = itemService;
        this.statisticsService = statisticsService;
    }

    @GetMapping("/")
    public String dashboard(Model model) {

        var boxes = boxService.findAll();

        long unpackedCount = boxes.stream()
                .filter(box -> box.isUnpacked())
                .count();

        int totalBoxes = boxes.size();

        int unpackingProgress = totalBoxes == 0
                ? 0
                : (int) (unpackedCount * 100 / totalBoxes);

        model.addAttribute("moves", moveService.findAll());
        model.addAttribute("rooms", roomService.findAll());
        model.addAttribute("boxes", boxes);
        model.addAttribute("items", itemService.findAll());

        model.addAttribute(
                "statistics",
                statisticsService.calculateStatistics()
        );

        model.addAttribute(
                "recommendedBoxes",
                boxService.getRecommendedOrder("priority")
        );

        model.addAttribute("unpackedCount", unpackedCount);
        model.addAttribute("totalBoxes", totalBoxes);
        model.addAttribute("unpackingProgress", unpackingProgress);

        return "dashboard";
    }
}
