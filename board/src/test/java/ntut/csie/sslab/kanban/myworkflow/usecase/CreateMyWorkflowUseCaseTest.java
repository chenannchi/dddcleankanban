package ntut.csie.sslab.kanban.myworkflow.usecase;

import org.junit.jupiter.api.Test;

import java.util.UUID;

public class CreateMyWorkflowUseCaseTest {
    @Test
    public void create_myworkflow_use_case(){
        CreateMyWorkflowUseCase createMyWorkflowUseCase = CreateMyWorkflow();
        CreateMyWorkflowInput input = new createMyWorkflowInput();

        input.setBoardId(UUID.randomUUID().toString());
        input.setWorkflowId(UUID.randomUUID().toString());
        input.setName("my workflow");
        CqrsOutput output = createMyWorkflowUseCase.execute(input);

        assertNotNull(output.getId());

    }
}
