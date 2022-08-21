package ntut.csie.sslab.kanban.myboard.usecase;

import ntut.csie.sslab.kanban.myboard.usecase.create.CreateMyBoardInput;
import ntut.csie.sslab.kanban.myboard.usecase.create.CreateMyBoardOutput;
import ntut.csie.sslab.kanban.myboard.usecase.create.CreateMyBoardUseCase;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertNotNull;

public class CreateMyBoardUseCaseTest {

    @Test
    public void create_myboard_use_case(){

        CreateMyBoardUseCase createMyBoardUseCase = new CreateMyBoardUseCase();
        CreateMyBoardInput input = new CreateMyBoardInput();
        input.setTeamId(UUID.randomUUID().toString());
        input.setBoardId(UUID.randomUUID().toString());
        input.setName("Scrum board");

        CreateMyBoardOutput output = createMyBoardUseCase.execute(input);

        assertNotNull(output.getId());
    }
}