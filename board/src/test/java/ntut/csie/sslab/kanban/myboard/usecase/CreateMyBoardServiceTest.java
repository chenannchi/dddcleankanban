package ntut.csie.sslab.kanban.myboard.usecase;

import ntut.csie.sslab.ddd.usecase.cqrs.CqrsOutput;
import ntut.csie.sslab.kanban.myboard.usecase.port.in.create.CreateMyBoardInput;
import ntut.csie.sslab.kanban.myboard.usecase.port.in.create.CreateMyBoardUseCase;
import ntut.csie.sslab.kanban.myboard.adapter.out.repository.MyBoardInMemoryRepository;
import ntut.csie.sslab.kanban.myboard.usecase.port.out.MyBoardRepository;
import ntut.csie.sslab.kanban.myboard.usecase.service.CreateMyBoardService;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CreateMyBoardServiceTest {

    @Test
    public void create_myboard_use_case(){

        MyBoardRepository repository = new MyBoardInMemoryRepository();
        CreateMyBoardUseCase createMyBoardService = new CreateMyBoardService(repository);
        CreateMyBoardInput input = new CreateMyBoardInput();
        input.setTeamId(UUID.randomUUID().toString());
        input.setBoardId(UUID.randomUUID().toString());
        input.setName("Scrum board");

        CqrsOutput output = createMyBoardService.execute(input);

        assertNotNull(output.getId());
        assertTrue(repository.findById(output.getId()).isPresent());
    }
}