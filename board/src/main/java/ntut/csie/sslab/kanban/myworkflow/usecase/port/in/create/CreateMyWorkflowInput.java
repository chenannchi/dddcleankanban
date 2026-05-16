package ntut.csie.sslab.kanban.myworkflow.usecase.port.in.create;

import ntut.csie.sslab.ddd.usecase.Input;

public class CreateMyWorkflowInput implements Input {
    private String boardId;
    private String workflowId;
    private String name;

    public void setBoardId(String boardId) {
        this.boardId = boardId;
    }

    public String getBoardId() {
        return boardId;
    }

    public void setName(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }

    public void setWorkflowId(String workflowId) {
        this.workflowId = workflowId;
    }

    public String getWorkflowId() {
        return workflowId;
    }
}
