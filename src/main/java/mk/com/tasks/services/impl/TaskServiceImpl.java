package mk.com.tasks.services.impl;

import mk.com.tasks.domain.dto.TaskDto;
import mk.com.tasks.domain.entities.Task;
import mk.com.tasks.domain.entities.TaskList;
import mk.com.tasks.mappers.TaskMapper;
import mk.com.tasks.repositories.TaskListRepository;
import mk.com.tasks.repositories.TaskRepository;
import mk.com.tasks.services.TaskService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;
    private final TaskListRepository taskListRepository;
    private final TaskMapper taskMapper;

    public TaskServiceImpl(TaskRepository taskRepository,
                           TaskListRepository taskListRepository,
                           TaskMapper taskMapper) {
        this.taskRepository = taskRepository;
        this.taskListRepository = taskListRepository;
        this.taskMapper = taskMapper;
    }

    @Override
    public List<TaskDto> findAll(UUID taskListId) {
        List<Task> tasks;

        if (taskListId != null) {
            tasks = taskRepository.findByTaskListId(taskListId);
        } else {
            tasks = taskRepository.findAll();
        }

        return tasks.stream()
                .map(taskMapper::toDto)
                .toList();
    }

    @Override
    public TaskDto findById(UUID id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        return taskMapper.toDto(task);
    }

    @Override
    public TaskDto create(UUID taskListId, TaskDto taskDto) {
        TaskList taskList = taskListRepository.findById(taskListId)
                .orElseThrow(() -> new RuntimeException("Task list not found"));

        Task task = taskMapper.fromDto(taskDto);
        task.setId(null);
        task.setTaskList(taskList);

        Task savedTask = taskRepository.save(task);
        return taskMapper.toDto(savedTask);
    }

    @Override
    public TaskDto update(UUID id, TaskDto taskDto) {
        Task existingTask = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        existingTask.setTitle(taskDto.title());
        existingTask.setDescription(taskDto.description());
        existingTask.setDueDate(taskDto.dueDate());
        existingTask.setPriority(taskDto.priority());
        existingTask.setStatus(taskDto.status());

        Task updatedTask = taskRepository.save(existingTask);
        return taskMapper.toDto(updatedTask);
    }

    @Override
    public void delete(UUID id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        taskRepository.delete(task);
    }
}
