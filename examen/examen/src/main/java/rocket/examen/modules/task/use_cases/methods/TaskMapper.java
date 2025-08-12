package rocket.examen.modules.task.use_cases.methods;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;
import rocket.examen.modules.task.entities.Tasks;

import java.util.List;

@Mapper
public interface TaskMapper {
    @Select("SELECT * FROM tasks WHERE task_id = #{task_id}")
    Tasks findById(Long id);

    @Select("SELECT * FROM tasks")
    List<Tasks> findAll();

    @Insert("INSERT INTO tasks(name, description, init_date) VALUES(#{name}, #{description}, #{init_date})")
    @Options(useGeneratedKeys = true, keyProperty = "task_id")
    void insert(Tasks tasks);

    //@Update("UPDATE task SET name=#{name}, description=#{description} WHERE task_id=#{id}")
    //void update(Tasks tasks);

    //@Delete("DELETE FROM task WHERE task_id = #{task_id}")
    //void delete(Long id);
}
