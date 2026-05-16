package ntut.csie.sslab.kanban.myworkflow.usecase;

import ntut.csie.sslab.ddd.usecase.cqrs.CqrsOutput;
import ntut.csie.sslab.kanban.myworkflow.entity.MyWorkflow;
import ntut.csie.sslab.kanban.myworkflow.usecase.create.CreateMyWorkflowInput;
import ntut.csie.sslab.kanban.myworkflow.usecase.create.CreateMyWorkflowUseCase;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.springframework.test.util.AssertionErrors.assertTrue;

public class CreateMyWorkflowUseCaseTest {
    @Test
    public void create_myworkflow_use_case(){
        MyWorkflowRepository repository = new MyWorkflowRepository();
        CreateMyWorkflowUseCase createMyWorkflowUseCase = new CreateMyWorkflowUseCase(repository);
        CreateMyWorkflowInput input = new CreateMyWorkflowInput();

        input.setBoardId(UUID.randomUUID().toString());
        input.setWorkflowId(UUID.randomUUID().toString());
        input.setName("my workflow");
        CqrsOutput output = createMyWorkflowUseCase.execute(input);

        assertNotNull(output.getId());
        assertTrue(repository.findById(output.getId()).isPresent());
    }
}
