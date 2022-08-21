package ntut.csie.sslab.kanban.myboard.adapter.out.repository;

import ntut.csie.sslab.kanban.myboard.entity.MyBoard;
import ntut.csie.sslab.kanban.myboard.usecase.port.out.MyBoardRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class MyBoardInMemoryRepository implements MyBoardRepository {

    private final List<MyBoard> store;

    public MyBoardInMemoryRepository(){
        store = new ArrayList<>();
    }

    @Override
    public Optional<MyBoard> findById(String boardId) {
        return store.stream().filter(x -> x.getBoardId().equals(boardId)).findAny();
    }

    @Override
    public void save(MyBoard board) {
        store.add(board);
    }
}
