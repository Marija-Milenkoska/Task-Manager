package mk.com.tasks.services;

import mk.com.tasks.domain.dto.TaskListDto;

import java.util.List;
import java.util.UUID;

public interface TaskListService {
    List<TaskListDto> findAll();
    TaskListDto findById(UUID id);
    TaskListDto create(TaskListDto taskListDto);
    TaskListDto update(UUID id, TaskListDto taskListDto);
    void delete(UUID id);
}