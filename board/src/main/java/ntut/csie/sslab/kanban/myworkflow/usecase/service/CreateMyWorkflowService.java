package ntut.csie.sslab.kanban.myworkflow.usecase.service;

import ntut.csie.sslab.ddd.usecase.DomainEventBus;
import ntut.csie.sslab.ddd.usecase.cqrs.CqrsOutput;
import ntut.csie.sslab.kanban.myworkflow.entity.MyWorkflow;
import ntut.csie.sslab.kanban.myworkflow.usecase.port.in.create.CreateMyWorkflowInput;
import ntut.csie.sslab.kanban.myworkflow.usecase.port.in.create.CreateMyWorkflowUseCase;
import ntut.csie.sslab.kanban.myworkflow.adapter.out.repository.MyWorkflowInMemoryRepository;
import ntut.csie.sslab.kanban.myworkflow.usecase.port.out.MyWorkflowRepository;

// 負責建構 Aggregate、儲存、並發佈事件到 DomainEventBus
public class CreateMyWorkflowService implements CreateMyWorkflowUseCase {
    private final MyWorkflowRepository repository;
    private final DomainEventBus domainEventBus;

    public CreateMyWorkflowService(MyWorkflowRepository repository, DomainEventBus domainEventBus) {
        this.repository = repository;
        this.domainEventBus = domainEventBus;
    }

    @Override
    public CqrsOutput execute(CreateMyWorkflowInput input) {
        MyWorkflow myWorkflow = new MyWorkflow(input.getBoardId(), input.getWorkflowId(), input.getName());
        repository.save(myWorkflow);
        domainEventBus.postAll(myWorkflow);
        return CqrsOutput.create().setId(myWorkflow.getWorkflowId());
    }
}
