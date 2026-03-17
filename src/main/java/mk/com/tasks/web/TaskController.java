package mk.com.tasks.web;

import mk.com.tasks.domain.dto.TaskDto;
import mk.com.tasks.services.TaskService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/tasks")
@CrossOrigin(origins = "*")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping
    public ResponseEntity<List<TaskDto>> findAll(
            @RequestParam(required = false) UUID taskListId
    ) {
        return ResponseEntity.ok(taskService.findAll(taskListId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskDto> findById(@PathVariable UUID id) {
        return ResponseEntity.ok(taskService.findById(id));
    }

    @PostMapping
    public ResponseEntity<TaskDto> create(
            @RequestParam UUID taskListId,
            @RequestBody TaskDto taskDto
    ) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(taskService.create(taskListId, taskDto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TaskDto> update(
            @PathVariable UUID id,
            @RequestBody TaskDto taskDto
    ) {
        return ResponseEntity.ok(taskService.update(id, taskDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        taskService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
