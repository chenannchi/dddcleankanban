package ntut.csie.sslab.kanban.myboard.usecase;

import com.google.common.eventbus.Subscribe;
import ntut.csie.sslab.ddd.adapter.gateway.GoogleEventBusAdapter;
import ntut.csie.sslab.ddd.usecase.DomainEventBus;
import ntut.csie.sslab.ddd.usecase.cqrs.CqrsOutput;
import ntut.csie.sslab.kanban.myboard.entity.event.MyBoardCreated;
import ntut.csie.sslab.kanban.myboard.usecase.port.in.create.CreateMyBoardInput;
import ntut.csie.sslab.kanban.myboard.usecase.port.in.create.CreateMyBoardUseCase;
import ntut.csie.sslab.kanban.myboard.adapter.out.repository.MyBoardInMemoryRepository;
import ntut.csie.sslab.kanban.myboard.usecase.port.out.MyBoardRepository;
import ntut.csie.sslab.kanban.myboard.usecase.service.CreateMyBoardService;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class CreateMyBoardServiceTest {

    @Test
    public void create_myboard_use_case(){

        DomainEventBus domainEventBus = new GoogleEventBusAdapter();
        FakeListener fakeListener = new FakeListener();
        domainEventBus.register(fakeListener);
        MyBoardRepository repository = new MyBoardInMemoryRepository();
        CreateMyBoardUseCase createMyBoardService = new CreateMyBoardService(repository, domainEventBus);
        CreateMyBoardInput input = new CreateMyBoardInput();
        input.setTeamId(UUID.randomUUID().toString());
        input.setBoardId(UUID.randomUUID().toString());
        input.setName("Scrum board");

        CqrsOutput output = createMyBoardService.execute(input);

        assertNotNull(output.getId());
        assertTrue(repository.findById(output.getId()).isPresent());
        assertEquals(1, fakeListener.counter);
    }

    public class FakeListener{
        public int counter = 0;

        @Subscribe
        public void whenMyBoardCreated(MyBoardCreated event){
            counter++;
        }
    }
}