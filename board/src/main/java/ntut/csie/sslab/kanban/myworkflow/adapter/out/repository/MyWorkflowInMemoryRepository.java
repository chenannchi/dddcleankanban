package ntut.csie.sslab.kanban.myworkflow.adapter.out.repository;

import ntut.csie.sslab.kanban.myworkflow.entity.MyWorkflow;
import ntut.csie.sslab.kanban.myworkflow.usecase.port.out.MyWorkflowRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class MyWorkflowInMemoryRepository implements MyWorkflowRepository {
    private final List<MyWorkflow> store;

    public MyWorkflowInMemoryRepository(){
        store = new ArrayList<>();
    }

    public Optional<MyWorkflow> findById(String workflowId) {
        return store.stream().filter(e -> e.getWorkflowId().equals(workflowId)).findFirst();
    }

    public void save(MyWorkflow myWorkflow) {
        store.add(myWorkflow);
    }


}
