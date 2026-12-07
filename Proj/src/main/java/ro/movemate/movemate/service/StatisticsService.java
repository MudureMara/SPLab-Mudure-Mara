
package ro.movemate.movemate.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import ro.movemate.movemate.dto.StatisticsResponse;
import ro.movemate.movemate.model.Move;
import ro.movemate.movemate.persistence.MoveRepository;
import ro.movemate.movemate.visitor.StatisticsVisitor;

@Service
public class StatisticsService {

    private final MoveRepository moveRepository;

    public StatisticsService(MoveRepository moveRepository) {
        this.moveRepository = moveRepository;
    }

    @Transactional(readOnly = true)
    public StatisticsResponse calculateStatistics() {

        StatisticsVisitor visitor = new StatisticsVisitor();

        for (Move move : moveRepository.findAll()) {
            move.accept(visitor);
        }

        return new StatisticsResponse(
                visitor.getRoomCount(),
                visitor.getBoxCount(),
                visitor.getItemCount(),
                visitor.getFragileItemCount(),
                visitor.getTotalEstimatedValue()
        );
    }
}
