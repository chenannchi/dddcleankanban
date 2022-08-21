package ntut.csie.sslab.kanban.myboard.entity;

public class MyBoard {
    private String teamId;
    private String boardId;
    private String name;

    public MyBoard(String teamId, String boardId, String name) {
        this.teamId = teamId;
        this.boardId = boardId;
        this.name = name;
    }

    public String getTeamId() {
        return teamId;
    }

    public String getBoardId() {
        return boardId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
