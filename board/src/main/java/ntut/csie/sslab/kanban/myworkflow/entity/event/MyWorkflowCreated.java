package ntut.csie.sslab.kanban.myworkflow.entity.event;

import ntut.csie.sslab.ddd.model.DomainEvent;
import ntut.csie.sslab.ddd.model.common.DateProvider;

public class MyWorkflowCreated extends DomainEvent {
    private String workflowId;
    private String name;
    private String boardId;

    public MyWorkflowCreated(String workflowId, String name, String boardId) {
        super(DateProvider.now());
        this.workflowId = workflowId;
        this.name = name;
        this.boardId = boardId;
    }

    public String workflowId() {
        return workflowId;
    }

    public String name() {
        return name;
    }

    public String boardId() {
        return boardId;
    }


}
