package ntut.csie.sslab.kanban.myworkflow.entity;

import ntut.csie.sslab.ddd.model.AggregateRoot;
import ntut.csie.sslab.kanban.myworkflow.entity.event.MyWorkflowCreated;

import java.util.List;

public class MyWorkflow extends AggregateRoot<String> {
    private String boardId;
    private String workflowId;
    private String name;

    public MyWorkflow(String boardId, String workflowId, String name) {
        super(workflowId);
        this.boardId = boardId;
        this.workflowId = workflowId;
        this.name = name;

        addDomainEvent(new MyWorkflowCreated(boardId, workflowId, name));
    }

    public String getBoardId() {
        return boardId;
    }

    public String getWorkflowId() {
        return workflowId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

}
