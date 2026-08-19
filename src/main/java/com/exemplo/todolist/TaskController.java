package com.exemplo.todolist;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@CrossOrigin(origins = "*")
public class TaskController {
    private final TaskRepository repository;

    public TaskController(TaskRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Task> listarOuBuscar(@RequestParam(required = false)String busca) {
        if (busca != null && !busca.trim() .isEmpty()) {
            return repository.findByTituloContainingIgnoreCase(busca);
        }
        return repository.findAll();
    }

    @PostMapping
    public ResponseEntity<?> criar (@RequestBody Task task) {
    if (task.getTitulo() == null || task.getTitulo().trim() .isEmpty()) {
        return ResponseEntity.badRequest().body("O título da tarefa é obrigatório!");
    }if (task.getStatus() == null || task.getStatus().isEmpty()) {
        task.setStatus("Pendente");
        }Task salva = repository.save(task);
    return ResponseEntity.ok(salva);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> atualizar(@PathVariable Long id, @RequestBody Task taskAtualizada) {
        return repository.findById(id).map(task -> {
            if (taskAtualizada.getTitulo() == null || taskAtualizada.getTitulo().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("O título da tarefa é obrigatório");
            }
            task.setTitulo(taskAtualizada.getTitulo());
            task.setDescricao(taskAtualizada.getDescricao());
            task.setDataPrevista(taskAtualizada.getDataPrevista());
            task.setStatus(taskAtualizada.getStatus());
            Task salva = repository.save(task);
            return ResponseEntity.ok().body((Object) salva);
        }).orElse((ResponseEntity.notFound().build()));
    }
@DeleteMapping("/{id}")
public ResponseEntity<Void> deletar(@PathVariable Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.notFound().build();
}
}
