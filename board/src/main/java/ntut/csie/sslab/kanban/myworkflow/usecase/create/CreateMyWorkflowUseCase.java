package ntut.csie.sslab.kanban.myworkflow.usecase.create;

import ntut.csie.sslab.ddd.usecase.cqrs.CqrsOutput;
import ntut.csie.sslab.kanban.myworkflow.entity.MyWorkflow;

public class CreateMyWorkflowUseCase {
    public CqrsOutput execute(CreateMyWorkflowInput input) {
        MyWorkflow myWorkflow = new MyWorkflow(input.getBoardId(), input.getWorkflowId(), input.getName());
        return CqrsOutput.create().setId(myWorkflow.getWorkflowId());
    }
}
