package ntut.csie.sslab.kanban.myboard.usecase.create;

import ntut.csie.sslab.kanban.myboard.entity.MyBoard;

public class CreateMyBoardUseCase {

    public CreateMyBoardOutput execute(CreateMyBoardInput input) {
        MyBoard board = new MyBoard(input.getTeamId(), input.getBoardId(), input.getName());

        CreateMyBoardOutput output = new CreateMyBoardOutput();
        output.setId(board.getBoardId());
        return output;
    }
}
