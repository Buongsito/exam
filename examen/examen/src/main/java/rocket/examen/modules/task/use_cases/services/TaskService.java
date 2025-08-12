package rocket.examen.modules.task.use_cases.services;

import org.springframework.stereotype.Service;
import rocket.examen.modules.task.entities.Tasks;
import rocket.examen.modules.task.use_cases.methods.TaskMapper;
import java.util.List;

@Service
public class TaskService {

    private final TaskMapper taskMapper;

    public TaskService(TaskMapper taskMapper) {
        this.taskMapper = taskMapper;
    }

    public Tasks findById(Long id) {
        return taskMapper.findById(id);
    }

    public List<Tasks> findAll() {
        return taskMapper.findAll();
    }

    public void insert(Tasks tasks) {
        taskMapper.insert(tasks);
    }

    //public void update(Tasks tasks) {
    //    taskMapper.update(tasks);
    //}

    //public void delete(Long id) {
    //    taskMapper.delete(id);
    //}
}
