package uz.salikhdev.todoinfinity.mapper;

import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;
import uz.salikhdev.todoinfinity.model.Todo;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;

@Component
public class TodoMapper implements RowMapper<Todo> {

    @Override
    public Todo mapRow(ResultSet rs, int rowNum) throws SQLException {
        long id = rs.getLong("id");
        String title = rs.getString("title");
        String description = rs.getString("description");
        Boolean done = rs.getBoolean("is_done");
        Timestamp createAt = rs.getTimestamp("create_at");
        Timestamp deleteAt = rs.getTimestamp("delete_at");
        return new Todo(id, title, description, done, createAt.toLocalDateTime(), deleteAt != null ? deleteAt.toLocalDateTime() : null);
    }
}
