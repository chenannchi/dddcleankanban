package ntut.csie.sslab.kanban.myworkflow.usecase.port.in.create;

import ntut.csie.sslab.ddd.usecase.cqrs.Command;
import ntut.csie.sslab.ddd.usecase.cqrs.CqrsOutput;

public interface CreateMyWorkflowUseCase extends Command<CreateMyWorkflowInput, CqrsOutput> {
}
