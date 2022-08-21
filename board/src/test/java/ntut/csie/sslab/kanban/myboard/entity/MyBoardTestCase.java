package ntut.csie.sslab.kanban.myboard.entity;

import ntut.csie.sslab.kanban.myboard.entity.event.MyBoardCreated;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MyBoardTestCase {

    @Test
    public void create_a_myboard_generates_a_myboard_created_domain_event(){

        MyBoard board = new MyBoard("", "", "");

        assertEquals(1, board.getDomainEvents().size());
        assertEquals(MyBoardCreated.class, board.getDomainEvents().get(0).getClass());
    }
}
