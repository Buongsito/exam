package rocket.examen.modules.task.adapters;

import org.springframework.web.bind.annotation.*;
import rocket.examen.modules.task.entities.Tasks;
import rocket.examen.modules.task.use_cases.services.TaskService;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@RestController
@RequestMapping("/task")
public class TaskController {

    private final TaskService taskService;
    public TaskController(TaskService taskService) {this.taskService = taskService;}

    @GetMapping("/{task_id}")
    public Tasks findById(@PathVariable Long id) {
        return taskService.findById(id);
    }

    @GetMapping
    public List<Tasks> findAll() {
        return taskService.findAll();
    }

    @PostMapping
    public void insert(@RequestBody Tasks tasks) {
        tasks.setInit_date(LocalDateTime.now());
        taskService.insert(tasks);
    }

    /*
    @PutMapping("/{id}")
    public void update(@PathVariable Long id, @RequestBody Tasks tasks) {
        user.setId(id);
        taskService.update(tasks);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        taskService.delete(id);
    }*/
}
