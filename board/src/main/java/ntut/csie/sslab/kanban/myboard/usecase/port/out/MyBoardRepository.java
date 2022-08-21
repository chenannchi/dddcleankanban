package ntut.csie.sslab.kanban.myboard.usecase.port.out;

import ntut.csie.sslab.kanban.myboard.entity.MyBoard;

import java.util.Optional;

public interface MyBoardRepository {
    Optional<MyBoard> findById(String boardId);

    void save(MyBoard board);
}
