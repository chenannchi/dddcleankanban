package ntut.csie.sslab.kanban.myboard.usecase.port.out;

import ntut.csie.sslab.kanban.myboard.entity.MyBoard;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class MyBoardRepository {

    private final List<MyBoard> store;

    public MyBoardRepository(){
        store = new ArrayList<>();
    }

    public Optional<MyBoard> findById(String boardId) {
        return store.stream().filter(x -> x.getBoardId().equals(boardId)).findAny();
    }

    public void save(MyBoard board) {
        store.add(board);
    }
}
