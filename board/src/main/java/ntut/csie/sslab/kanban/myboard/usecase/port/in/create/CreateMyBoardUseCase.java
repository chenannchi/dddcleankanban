package ntut.csie.sslab.kanban.myboard.usecase.port.in.create;

import ntut.csie.sslab.ddd.usecase.cqrs.Command;
import ntut.csie.sslab.ddd.usecase.cqrs.CqrsOutput;

public interface CreateMyBoardUseCase extends Command<CreateMyBoardInput, CqrsOutput> {
}
