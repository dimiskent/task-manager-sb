package be.skenteridis.taskmanager.service;

import be.skenteridis.taskmanager.model.Task;
import be.skenteridis.taskmanager.repository.TaskRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class TaskService {
    private final TaskRepository repository;
    public TaskService(TaskRepository taskRepository) {
        repository = taskRepository;
    }

    public ResponseEntity<?> getTasks() {
        List<Task> tasks = repository.findAll();
        if(tasks.isEmpty()) return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        else return ResponseEntity.ok(tasks);
    }

    public ResponseEntity<?> getTaskByID(Long id) {
        Task task = repository.findById(id).orElse(null);
        if(task == null) return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", "Task not found!"));
        else return ResponseEntity.ok(task);
    }

    public ResponseEntity<?> createTask(Task task) {
        repository.save(task);
        return ResponseEntity.ok(Map.of("success", "Task added successfully!"));
    }

    public ResponseEntity<?> completeTask(Long id) {
        Task task = repository.findById(id).map(t -> {
            t.setCompleted(true);
            return t;
        }).orElse(null);
        if(task == null) return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", "Task not found!"));
        repository.save(task);
        return ResponseEntity.ok(Map.of("success", "Task completed successfully!"));
    }

    public ResponseEntity<?> updateTask(Long id, Task newTask) {
        Task task = repository.findById(id).map(t -> {
            t.setName(newTask.getName());
            t.setDescription(newTask.getDescription());
            t.setCompleted(newTask.isCompleted());
            return t;
        }).orElse(null);
        if(task == null) return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", "Task not found!"));
        repository.save(task);
        return ResponseEntity.ok(task);
    }

    public ResponseEntity<?> deleteTask(Long id) {
        Task task = repository.findById(id).orElse(null);
        if(task == null) return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", "Task not found!"));
        repository.delete(task);
        return ResponseEntity.ok(Map.of("success", "Task deleted successfully!"));
    }
}
