package ntut.csie.sslab.kanban.myboard.usecase.create;

import ntut.csie.sslab.ddd.usecase.cqrs.CqrsOutput;
import ntut.csie.sslab.kanban.myboard.entity.MyBoard;

public class CreateMyBoardUseCase {

    public CreateMyBoardUseCase(MyBoardRepository repository) {
    }

    public CqrsOutput execute(CreateMyBoardInput input) {
        MyBoard board = new MyBoard(input.getTeamId(), input.getBoardId(), input.getName());

        return CqrsOutput.create().setId(board.getBoardId());
    }
}
