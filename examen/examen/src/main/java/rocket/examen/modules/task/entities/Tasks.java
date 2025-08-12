package rocket.examen.modules.task.entities;

import javax.persistence.Column;
import java.time.LocalDateTime;
import java.util.Date;

public class Tasks {
    private int task_id;
    private String name;
    private String description;
    @Column(name = "init_date", columnDefinition = "TIMESTAMP")
    private LocalDateTime init_date;

    public int getTask_id() {
        return task_id;
    }

    public void setTask_id(int task_id) {
        this.task_id = task_id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDateTime getInit_date() {
        return init_date;
    }

    public void setInit_date(LocalDateTime init_date) {
        this.init_date = init_date;
    }
}
