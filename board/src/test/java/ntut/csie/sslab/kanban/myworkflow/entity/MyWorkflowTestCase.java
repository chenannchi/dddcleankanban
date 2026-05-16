package ntut.csie.sslab.kanban.myworkflow.entity;

import ntut.csie.sslab.kanban.myworkflow.entity.event.MyWorkflowCreated;
import org.junit.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class MyWorkflowTestCase {
    @Test
    public void create_a_myworkflow_generates_a_myworkflow_created_domain_event() {
        MyWorkflow workflow = new MyWorkflow("","","");

        assertEquals(1, workflow.getDomainEvents().size());
        assertEquals(MyWorkflowCreated.class, workflow.getDomainEvents().get(0).getClass());
    }
}
