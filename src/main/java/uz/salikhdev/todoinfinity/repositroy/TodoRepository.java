package uz.salikhdev.todoinfinity.repositroy;

import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import uz.salikhdev.todoinfinity.mapper.TodoMapper;
import uz.salikhdev.todoinfinity.model.Todo;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class TodoRepository {

    private final JdbcTemplate jdbcTemplate;
    private final TodoMapper todoMapper;

    public void createTodo(Todo todo) {
        String query = "INSERT INTO todo (title, description) VALUES (?, ?)";
        jdbcTemplate.update(query, todo.getTitle(), todo.getDescription());
    }

    public Todo getTodoById(Long id) {
        String query = "SELECT * FROM todo WHERE id = ?";
        return jdbcTemplate.queryForObject(query, todoMapper, id);
    }

    public List<Todo> getAll() {
        String query = "SELECT * FROM todo";
        return jdbcTemplate.query(query, todoMapper);
    }

    public void deleteTodo(Long id) {
        String query = "DELETE FROM todo WHERE id = ?";
        jdbcTemplate.update(query, id);
    }
}
