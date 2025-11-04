package be.skenteridis.taskmanager.controller;

import be.skenteridis.taskmanager.model.Task;
import be.skenteridis.taskmanager.service.TaskService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/tasks")
public class TaskController {
    private final TaskService service;
    public TaskController(TaskService taskService) {
        service = taskService;
    }

    @GetMapping
    public ResponseEntity<?> getTasks() {
        return service.getTasks();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getTasksByID(@PathVariable Long id) {
        return service.getTaskByID(id);
    }

    @PostMapping
    public ResponseEntity<?> createTask(@RequestBody Task task) {
        return service.createTask(task);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateTask(@PathVariable Long id, @RequestBody Task task) {
        return service.updateTask(id, task);
    }

    @PatchMapping("/{id}/done")
    public ResponseEntity<?> completeTask(@PathVariable Long id) {
        return service.completeTask(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteTask(@PathVariable Long id) {
        return service.deleteTask(id);
    }
}
