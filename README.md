# Create MyWorkflow 實作順序（可照抄流程）

> 目標：完成 `create myworkflow`。
> <br/>
> 核心概念：**先寫測試 -> 補最小程式讓它編譯 -> 讓測試通過 -> 再重構**。

---

## 1) 先寫 Use Case 測試（可先不能編譯）
**檔案：**
- `board/src/test/java/.../myworkflow/usecase/CreateMyWorkflowServiceTest.java`

**要做：**
- 建立 `create_myworkflow_use_case()`
- 準備 input：`boardId`、`workflowId`、`name`
- 呼叫 `createMyWorkflowService.execute(input)`
- 驗證：
  - output 有 id
  - repository 找得到資料

---

## 2) 建立 Input 與 Use Case 介面
**檔案：**
- `.../myworkflow/usecase/port/in/create/CreateMyWorkflowInput.java`
- `.../myworkflow/usecase/port/in/create/CreateMyWorkflowUseCase.java`

**要做：**
- `CreateMyWorkflowInput` 放必要欄位
- `CreateMyWorkflowUseCase`（extends `Command<CreateMyWorkflowInput, CqrsOutput>`）

---

## 3) 建立 Aggregate 與 Domain Event
**檔案：**
- `.../myworkflow/entity/MyWorkflow.java`
- `.../myworkflow/entity/event/MyWorkflowCreated.java`

**要做：**
- `MyWorkflow extends AggregateRoot<String>`
- constructor 呼叫 `super(workflowId)`
- constructor 內 `addDomainEvent(new MyWorkflowCreated(...))`

---

## 4) 建立 Repository Port + Adapter
**檔案：**
- `.../myworkflow/usecase/port/out/MyWorkflowRepository.java`（Port / 介面）
- `.../myworkflow/adapter/out/repository/MyWorkflowInMemoryRepository.java`（Adapter / 實作）

**要做：**
- 介面定義 `findById`、`save`
- in-memory 版本先讓測試可跑

---

## 5) 補齊 Service 主流程
**檔案：**
- `.../myworkflow/usecase/service/CreateMyWorkflowService.java`

**要做：**
1. `implements CreateMyWorkflowUseCase`
2. 注入 `MyWorkflowRepository` + `DomainEventBus`
3. `execute()` 內流程：
  - `new MyWorkflow(...)`
  - `repository.save(myWorkflow)`
  - `domainEventBus.postAll(myWorkflow)`
  - `return CqrsOutput.create().setId(myWorkflow.getWorkflowId())`

---

## 6) 在測試驗證事件真的有發佈
**檔案：**
- `.../myworkflow/usecase/CreateMyWorkflowServiceTest.java`

**要做：**
- 建立 `DomainEventBus`（`GoogleEventBusAdapter`）
- 註冊 `FakeListener`（`@Subscribe`）
- 呼叫 service 後檢查 `fakeListener.counter == 1`

---

## 7) 重構重點（這次你已做到）
- service 依賴介面（`MyWorkflowRepository`）而非具體實作
- use case 介面與 service 實作分離
- event 發佈責任留在 use case（不是 repository）

---

# Create Stage 對照替換表

- `MyWorkflow` -> `Stage`（或 `Workflow` aggregate 裡的 `createStage(...)`）
- `MyWorkflowCreated` -> `StageCreated`
- `CreateMyWorkflowInput` -> `CreateStageInput`
- `CreateMyWorkflowUseCase` -> `CreateStageUseCase`
- `CreateMyWorkflowService` -> `CreateStageService`
- `MyWorkflowRepository` -> `StageRepository`（或 `WorkflowRepository`，看你的聚合邊界）
- `create_myworkflow_use_case()` -> `create_stage_use_case()`
- `domainEventBus.postAll(myWorkflow)` -> `domainEventBus.postAll(stageOrWorkflowAggregate)`

> 若 Stage 是 Workflow 的內部行為，通常是：載入 `Workflow` -> `workflow.createStage(...)` -> `repository.save(workflow)` -> `postAll(workflow)`。

---

# 一句話記憶版

**先用測試定義行為，再補最小實作讓它過；事件由 Aggregate 產生、由 Service 透過 EventBus 發佈。**


[//]: # (根據pom.xml的dependency順序重新做:)

[//]: # (1.Lifecycle:install dddcore)

[//]: # (2.Lifecycle:install account、Lifecycle:install board)

[//]: # (3.Lifecycle:install team)

[//]: # (4.console: mvn package spring-boot:repackage // package monomain)

[//]: # (//install是把module裝進maven local repository&#40;C:\Users\ezKanban\.m2\repository&#41;)

[//]: # (//當code更新時應先將repository/ntut整個刪重新install掉再全部)