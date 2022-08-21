package ntut.csie.sslab.kanban.myboard.usecase;

import ntut.csie.sslab.ddd.usecase.cqrs.CqrsOutput;
import ntut.csie.sslab.kanban.myboard.usecase.create.CreateMyBoardInput;
import ntut.csie.sslab.kanban.myboard.usecase.create.CreateMyBoardUseCase;
import ntut.csie.sslab.kanban.myboard.usecase.create.MyBoardRepository;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CreateMyBoardUseCaseTest {

    @Test
    public void create_myboard_use_case(){

        MyBoardRepository repository = new MyBoardRepository();
        CreateMyBoardUseCase createMyBoardUseCase = new CreateMyBoardUseCase(repository);
        CreateMyBoardInput input = new CreateMyBoardInput();
        input.setTeamId(UUID.randomUUID().toString());
        input.setBoardId(UUID.randomUUID().toString());
        input.setName("Scrum board");

        CqrsOutput output = createMyBoardUseCase.execute(input);

        assertNotNull(output.getId());
        assertTrue(repository.findById(output.getId()).isPresent());
    }
}