package ntut.csie.sslab.kanban.myworkflow.usecase.create;

import ntut.csie.sslab.ddd.usecase.cqrs.CqrsOutput;
import ntut.csie.sslab.kanban.myworkflow.entity.MyWorkflow;
import ntut.csie.sslab.kanban.myworkflow.usecase.MyWorkflowRepository;

public class CreateMyWorkflowService {
    private final MyWorkflowRepository repository;
    public CreateMyWorkflowService(MyWorkflowRepository repository) {
        this.repository = repository;
    }

    public CqrsOutput execute(CreateMyWorkflowInput input) {
        MyWorkflow myWorkflow = new MyWorkflow(input.getBoardId(), input.getWorkflowId(), input.getName());
        repository.save(myWorkflow);
        return CqrsOutput.create().setId(myWorkflow.getWorkflowId());
    }
}
