package mk.com.tasks.services.impl;

import mk.com.tasks.domain.dto.TaskListDto;
import mk.com.tasks.domain.entities.TaskList;
import mk.com.tasks.mappers.TaskListMapper;
import mk.com.tasks.repositories.TaskListRepository;
import mk.com.tasks.services.TaskListService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class TaskListServiceImpl implements TaskListService {

    private final TaskListRepository taskListRepository;
    private final TaskListMapper taskListMapper;

    public TaskListServiceImpl(TaskListRepository taskListRepository,
                               TaskListMapper taskListMapper) {
        this.taskListRepository = taskListRepository;
        this.taskListMapper = taskListMapper;
    }

    @Override
    public List<TaskListDto> findAll() {
        return taskListRepository.findAll().stream()
                .map(taskListMapper::toDto)
                .toList();
    }

    @Override
    public TaskListDto findById(UUID id) {
        TaskList taskList = taskListRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task list not found"));

        return taskListMapper.toDto(taskList);
    }

    @Override
    public TaskListDto create(TaskListDto taskListDto) {
        TaskList taskList = taskListMapper.fromDto(taskListDto);
        taskList.setId(null);

        TaskList savedTaskList = taskListRepository.save(taskList);
        return taskListMapper.toDto(savedTaskList);
    }

    @Override
    public TaskListDto update(UUID id, TaskListDto taskListDto) {
        TaskList existingTaskList = taskListRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task list not found"));

        existingTaskList.setTitle(taskListDto.title());
        existingTaskList.setDescription(taskListDto.description());

        TaskList updatedTaskList = taskListRepository.save(existingTaskList);
        return taskListMapper.toDto(updatedTaskList);
    }

    @Override
    public void delete(UUID id) {
        TaskList taskList = taskListRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task list not found"));

        taskListRepository.delete(taskList);
    }
}