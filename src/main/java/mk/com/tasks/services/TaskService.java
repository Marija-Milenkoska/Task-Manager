package mk.com.tasks.services;

import mk.com.tasks.domain.dto.TaskDto;

import java.util.List;
import java.util.UUID;

public interface TaskService {
    List<TaskDto> findAll(UUID taskListId);
    TaskDto findById(UUID id);
    TaskDto create(UUID taskListId, TaskDto taskDto);
    TaskDto update(UUID id, TaskDto taskDto);
    void delete(UUID id);
}