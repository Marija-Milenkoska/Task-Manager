package mk.com.tasks.mappers;

import mk.com.tasks.domain.dto.TaskDto;
import mk.com.tasks.domain.entities.Task;

public interface TaskMapper {
    Task fromDto(TaskDto taskDto);
    TaskDto toDto(Task task);
}
