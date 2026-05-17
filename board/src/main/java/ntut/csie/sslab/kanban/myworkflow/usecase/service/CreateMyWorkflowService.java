package ntut.csie.sslab.kanban.myworkflow.usecase.service;

import ntut.csie.sslab.ddd.usecase.DomainEventBus;
import ntut.csie.sslab.ddd.usecase.cqrs.CqrsOutput;
import ntut.csie.sslab.kanban.myworkflow.entity.MyWorkflow;
import ntut.csie.sslab.kanban.myworkflow.usecase.port.in.create.CreateMyWorkflowInput;
import ntut.csie.sslab.kanban.myworkflow.adapter.out.repository.MyWorkflowInMemoryRepository;

public class CreateMyWorkflowService {
    private final MyWorkflowInMemoryRepository repository;
    private final DomainEventBus domainEventBus;
    public CreateMyWorkflowService(MyWorkflowInMemoryRepository repository, DomainEventBus domainEventBus) {
        this.repository = repository;
        this.domainEventBus = domainEventBus;
    }

    public CqrsOutput execute(CreateMyWorkflowInput input) {
        MyWorkflow myWorkflow = new MyWorkflow(input.getBoardId(), input.getWorkflowId(), input.getName());
        repository.save(myWorkflow);
        domainEventBus.postAll(myWorkflow);
        return CqrsOutput.create().setId(myWorkflow.getWorkflowId());
    }
}
