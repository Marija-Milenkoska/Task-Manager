package mk.com.tasks.mappers;

import mk.com.tasks.domain.dto.TaskListDto;
import mk.com.tasks.domain.entities.TaskList;

public interface TaskListMapper {
    TaskList fromDto(TaskListDto taskListDto);
    TaskListDto toDto(TaskList taskList);
}
