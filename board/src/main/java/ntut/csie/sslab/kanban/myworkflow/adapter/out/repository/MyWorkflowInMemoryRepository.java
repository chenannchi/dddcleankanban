package ntut.csie.sslab.kanban.myworkflow.adapter.out.repository;

import ntut.csie.sslab.kanban.myworkflow.entity.MyWorkflow;
import ntut.csie.sslab.kanban.myworkflow.usecase.port.out.MyWorkflowRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class MyWorkflowInMemoryRepository implements MyWorkflowRepository {

    //  repository 的 in-memory 實作，用於測試
    private final List<MyWorkflow> store;

    public MyWorkflowInMemoryRepository() {
        this.store = new ArrayList<>();
    }

    @Override
    public Optional<MyWorkflow> findById(String workflowId) {
        return store.stream().filter(x -> x.getWorkflowId().equals(workflowId)).findAny();
    }

    @Override
    public void save(MyWorkflow myWorkflow) {
        store.add(myWorkflow);
    }
}
