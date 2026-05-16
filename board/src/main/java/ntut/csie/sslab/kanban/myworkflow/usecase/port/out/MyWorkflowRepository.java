package ntut.csie.sslab.kanban.myworkflow.usecase.port.out;

import ntut.csie.sslab.kanban.myworkflow.entity.MyWorkflow;

import java.util.Optional;

public interface MyWorkflowRepository {
    Optional<MyWorkflow> findById(String workflowId);
    void save(MyWorkflow myWorkflow);
}
