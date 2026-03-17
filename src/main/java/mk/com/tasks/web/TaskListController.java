package mk.com.tasks.web;

import mk.com.tasks.domain.dto.TaskListDto;
import mk.com.tasks.services.TaskListService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/task-lists")
@CrossOrigin(origins = "*")
public class TaskListController {

    private final TaskListService taskListService;

    public TaskListController(TaskListService taskListService) {
        this.taskListService = taskListService;
    }

    @GetMapping
    public ResponseEntity<List<TaskListDto>> findAll() {
        return ResponseEntity.ok(taskListService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskListDto> findById(@PathVariable UUID id) {
        return ResponseEntity.ok(taskListService.findById(id));
    }

    @PostMapping
    public ResponseEntity<TaskListDto> create(@RequestBody TaskListDto taskListDto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(taskListService.create(taskListDto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TaskListDto> update(
            @PathVariable UUID id,
            @RequestBody TaskListDto taskListDto
    ) {
        return ResponseEntity.ok(taskListService.update(id, taskListDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        taskListService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
