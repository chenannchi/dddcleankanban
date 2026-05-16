package ntut.csie.sslab.kanban.myworkflow.entity;

public class MyWorkflow {
    private String boardId;
    private String workflowId;
    private String name;
    public MyWorkflow(String boardId, String workflowId, String name) {
        this.boardId = boardId;
        this.workflowId = workflowId;
        this.name = name;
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
