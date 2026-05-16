package ntut.csie.sslab.kanban.myworkflow.usecase.port.out;

import ntut.csie.sslab.kanban.myworkflow.entity.MyWorkflow;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class MyWorkflowRepository {
    private final List<MyWorkflow> store;

    public MyWorkflowRepository(){
        store = new ArrayList<>();
    }

    public Optional<MyWorkflow> findById(String workflowId) {
        return store.stream().filter(e -> e.getWorkflowId().equals(workflowId)).findFirst();
    }

    public void save(MyWorkflow myWorkflow) {
        store.add(myWorkflow);
    }


}
