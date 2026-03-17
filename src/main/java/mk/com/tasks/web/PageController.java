package mk.com.tasks.web;

import mk.com.tasks.domain.dto.TaskDto;
import mk.com.tasks.domain.dto.TaskListDto;
import mk.com.tasks.services.TaskListService;
import mk.com.tasks.services.TaskService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@Controller
public class PageController {

    private final TaskListService taskListService;
    private final TaskService taskService;

    public PageController(TaskListService taskListService, TaskService taskService) {
        this.taskListService = taskListService;
        this.taskService = taskService;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("taskLists", taskListService.findAll());
        model.addAttribute("taskListDto", new TaskListDto(null, "", "", 0, 0.0, null));
        return "index";
    }

    @PostMapping("/task-lists")
    public String createTaskList(@ModelAttribute TaskListDto taskListDto) {
        taskListService.create(taskListDto);
        return "redirect:/";
    }

    @GetMapping("/task-lists/{id}")
    public String viewTaskList(@PathVariable UUID id, Model model) {
        TaskListDto taskList = taskListService.findById(id);
        model.addAttribute("taskList", taskList);
        model.addAttribute("tasks", taskService.findAll(id));
        model.addAttribute("taskDto", new TaskDto(null, "", "", null, null, null));
        return "task-list-details";
    }

    @PostMapping("/task-lists/{id}/tasks")
    public String createTask(@PathVariable UUID id, @ModelAttribute TaskDto taskDto) {
        taskService.create(id, taskDto);
        return "redirect:/task-lists/" + id;
    }

    @PostMapping("/task-lists/{id}/delete")
    public String deleteTaskList(@PathVariable UUID id) {
        taskListService.delete(id);
        return "redirect:/";
    }

    @PostMapping("/tasks/{id}/delete")
    public String deleteTask(@PathVariable UUID id, @RequestParam UUID taskListId) {
        taskService.delete(id);
        return "redirect:/task-lists/" + taskListId;
    }
}