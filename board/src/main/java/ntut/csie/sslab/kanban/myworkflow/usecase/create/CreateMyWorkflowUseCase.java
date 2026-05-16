package ntut.csie.sslab.kanban.myworkflow.usecase.create;

import ntut.csie.sslab.ddd.usecase.cqrs.CqrsOutput;

public class CreateMyWorkflowUseCase {
    public CqrsOutput execute(CreateMyWorkflowInput input) {
        return CqrsOutput.create();
    }
}
