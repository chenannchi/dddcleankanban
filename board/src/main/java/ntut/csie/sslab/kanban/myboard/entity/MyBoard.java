package ntut.csie.sslab.kanban.myboard.entity;

import ntut.csie.sslab.ddd.model.AggregateRoot;
import ntut.csie.sslab.kanban.myboard.entity.event.MyBoardCreated;

public class MyBoard extends AggregateRoot<String> {
    private String teamId;
    private String boardId;
    private String name;

    public MyBoard(String teamId, String boardId, String name) {
        super(boardId);
        this.teamId = teamId;
        this.boardId = boardId;
        this.name = name;

        addDomainEvent(new MyBoardCreated(teamId, boardId, name));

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
