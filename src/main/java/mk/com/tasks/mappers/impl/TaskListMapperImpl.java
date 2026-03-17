package mk.com.tasks.mappers.impl;

import mk.com.tasks.domain.dto.TaskDto;
import mk.com.tasks.domain.dto.TaskListDto;
import mk.com.tasks.domain.entities.Task;
import mk.com.tasks.domain.entities.TaskList;
import mk.com.tasks.domain.entities.TaskStatus;
import mk.com.tasks.mappers.TaskListMapper;
import mk.com.tasks.mappers.TaskMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class TaskListMapperImpl implements TaskListMapper {

    private final TaskMapper taskMapper;

    public TaskListMapperImpl(TaskMapper taskMapper) {
        this.taskMapper = taskMapper;
    }

    @Override
    public TaskList fromDto(TaskListDto taskListDto) {
        List<Task> mappedTasks = Optional.ofNullable(taskListDto.tasks())
                .map(tasks -> tasks.stream()
                        .map(taskMapper::fromDto)
                        .toList())
                .orElse(null);

        return new TaskList(
                taskListDto.id(),
                taskListDto.title(),
                taskListDto.description(),
                mappedTasks,
                null,
                null
        );
    }

    @Override
    public TaskListDto toDto(TaskList taskList) {
        List<TaskDto> mappedTasks = Optional.ofNullable(taskList.getTasks())
                .map(tasks -> tasks.stream()
                        .map(taskMapper::toDto)
                        .toList())
                .orElse(List.of());

        return new TaskListDto(
                taskList.getId(),
                taskList.getTitle(),
                taskList.getDescription(),
                mappedTasks.size(),
                calculateTaskListProgress(taskList.getTasks()),
                mappedTasks
        );
    }

    private Double calculateTaskListProgress(List<Task> tasks) {
        if (tasks == null || tasks.isEmpty()) {
            return 0.0;
        }

        long closedTaskCount = tasks.stream()
                .filter(task -> TaskStatus.CLOSED == task.getStatus())
                .count();

        return (double) closedTaskCount / tasks.size();
    }
}