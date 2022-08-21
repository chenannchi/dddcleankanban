package ntut.csie.sslab.kanban.myboard.usecase.service;

import ntut.csie.sslab.ddd.usecase.DomainEventBus;
import ntut.csie.sslab.ddd.usecase.cqrs.CqrsOutput;
import ntut.csie.sslab.kanban.myboard.entity.MyBoard;
import ntut.csie.sslab.kanban.myboard.usecase.port.in.create.CreateMyBoardInput;
import ntut.csie.sslab.kanban.myboard.usecase.port.in.create.CreateMyBoardUseCase;
import ntut.csie.sslab.kanban.myboard.usecase.port.out.MyBoardRepository;

public class CreateMyBoardService implements CreateMyBoardUseCase {

    private final MyBoardRepository repository;
    private final DomainEventBus domainEventBus;

    public CreateMyBoardService(MyBoardRepository repository, DomainEventBus domainEventBus) {
        this.repository = repository;
        this.domainEventBus = domainEventBus;
    }

    @Override
    public CqrsOutput execute(CreateMyBoardInput input) {
        MyBoard board = new MyBoard(input.getTeamId(), input.getBoardId(), input.getName());

        repository.save(board);
        domainEventBus.postAll(board);

        return CqrsOutput.create().setId(board.getBoardId());
    }
}
