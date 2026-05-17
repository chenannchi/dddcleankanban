package ntut.csie.sslab.kanban.myworkflow.usecase;

import com.google.common.eventbus.Subscribe;
import ntut.csie.sslab.ddd.adapter.gateway.GoogleEventBusAdapter;
import ntut.csie.sslab.ddd.usecase.DomainEventBus;
import ntut.csie.sslab.ddd.usecase.cqrs.CqrsOutput;
import ntut.csie.sslab.kanban.myworkflow.entity.event.MyWorkflowCreated;
import ntut.csie.sslab.kanban.myworkflow.usecase.port.in.create.CreateMyWorkflowInput;
import ntut.csie.sslab.kanban.myworkflow.adapter.out.repository.MyWorkflowInMemoryRepository;
import ntut.csie.sslab.kanban.myworkflow.usecase.port.out.MyWorkflowRepository;
import ntut.csie.sslab.kanban.myworkflow.usecase.service.CreateMyWorkflowService;
import ntut.csie.sslab.kanban.myworkflow.usecase.port.in.create.CreateMyWorkflowUseCase;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class CreateMyWorkflowServiceTest {
    @Test
    public void create_myworkflow_use_case(){
        DomainEventBus domainEventBus = new GoogleEventBusAdapter();
        FakeListener fakeListener = new FakeListener();
        domainEventBus.register(fakeListener);
        MyWorkflowRepository repository = new MyWorkflowInMemoryRepository();
        CreateMyWorkflowUseCase createMyWorkflowService = new CreateMyWorkflowService(repository, domainEventBus);
        CreateMyWorkflowInput input = new CreateMyWorkflowInput();

        input.setBoardId(UUID.randomUUID().toString());
        input.setWorkflowId(UUID.randomUUID().toString());
        input.setName("my workflow");
        CqrsOutput output = createMyWorkflowService.execute(input);

        assertNotNull(output.getId());
        assertTrue(repository.findById(output.getId()).isPresent());
        assertEquals(1, fakeListener.counter);
    }

    public class FakeListener {
        public int counter = 0;
        @Subscribe
        public void whenMyWorkflowCreated(MyWorkflowCreated event) {
            counter++;
        }
    }
}
