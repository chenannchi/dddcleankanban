package ntut.csie.sslab.kanban.myboard.usecase.create;

import ntut.csie.sslab.ddd.usecase.cqrs.CqrsOutput;
import ntut.csie.sslab.kanban.myboard.entity.MyBoard;

public class CreateMyBoardUseCase {

    private final MyBoardRepository repository;
    public CreateMyBoardUseCase(MyBoardRepository repository) {
        this.repository = repository;
    }

    public CqrsOutput execute(CreateMyBoardInput input) {
        MyBoard board = new MyBoard(input.getTeamId(), input.getBoardId(), input.getName());

        repository.save(board);

        return CqrsOutput.create().setId(board.getBoardId());
    }
}
