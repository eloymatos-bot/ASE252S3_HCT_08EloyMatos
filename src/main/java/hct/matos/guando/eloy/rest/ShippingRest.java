package pe.edu.vallegrande.practica;

import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/tasks")
@CrossOrigin(origins = "http://localhost:4200")
public class TaskRest {
    private final TaskRepository repository;

    public TaskRest(TaskRepository repository) { this.repository = repository; }

    @GetMapping
    public List<Task> list(@RequestParam(defaultValue = "true") boolean active) {
        return repository.findByActiveOrderByIdAsc(active);
    }

    @GetMapping("/{id}")
    public Task get(@PathVariable Integer id) { return find(id); }

    @PostMapping
    public ResponseEntity<Task> create(@Valid @RequestBody Task input) {
        input.setId(null);
        input.setActive(true);
        Task saved = repository.save(input);
        return ResponseEntity.created(URI.create("/api/tasks/" + saved.getId())).body(saved);
    }

    @PutMapping("/{id}")
    public Task edit(@PathVariable Integer id, @Valid @RequestBody Task input) {
        Task task = find(id);
        task.setTitle(input.getTitle());
        task.setDescription(input.getDescription());
        return repository.save(task);
    }

    @PatchMapping("/{id}/deactivate")
    public Task deactivate(@PathVariable Integer id) {
        Task task = find(id);
        task.setActive(false);
        return repository.save(task);
    }

    @PatchMapping("/{id}/restore")
    public Task restore(@PathVariable Integer id) {
        Task task = find(id);
        task.setActive(true);
        return repository.save(task);
    }

    private Task find(Integer id) {
        return repository.findById(id).orElseThrow(
            () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Tarea no encontrada"));
    }
}
