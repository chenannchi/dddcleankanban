package ntut.csie.sslab.kanban.myworkflow.usecase;

import ntut.csie.sslab.ddd.usecase.cqrs.CqrsOutput;
import ntut.csie.sslab.kanban.myworkflow.usecase.port.in.create.CreateMyWorkflowInput;
import ntut.csie.sslab.kanban.myworkflow.usecase.service.CreateMyWorkflowService;


import ntut.csie.sslab.kanban.myworkflow.adapter.out.repository.MyWorkflowInMemoryRepository;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class CreateMyWorkflowServiceTest {
    @Test
    public void create_myworkflow_use_case(){
        MyWorkflowInMemoryRepository repository = new MyWorkflowInMemoryRepository();
        CreateMyWorkflowService createMyWorkflowService = new CreateMyWorkflowService(repository);
        CreateMyWorkflowInput input = new CreateMyWorkflowInput();

        input.setBoardId(UUID.randomUUID().toString());
        input.setWorkflowId(UUID.randomUUID().toString());
        input.setName("my workflow");
        CqrsOutput output = createMyWorkflowService.execute(input);

        assertNotNull(output.getId());
        assertTrue(repository.findById(output.getId()).isPresent());
    }
}
