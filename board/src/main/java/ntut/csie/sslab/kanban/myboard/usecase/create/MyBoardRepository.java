package ntut.csie.sslab.kanban.myboard.usecase.create;

import ntut.csie.sslab.kanban.myboard.entity.MyBoard;

import java.util.Optional;

public class MyBoardRepository {

    public Optional<MyBoard> findById(String boardId) {
        return Optional.empty();
    }
}
