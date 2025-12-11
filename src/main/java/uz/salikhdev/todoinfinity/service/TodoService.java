package uz.salikhdev.todoinfinity.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import uz.salikhdev.todoinfinity.model.Todo;
import uz.salikhdev.todoinfinity.repositroy.TodoRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TodoService {

    private final TodoRepository repository;

    public void createTodo(String title, String description) {
        try {
            Todo todo = Todo.builder()
                    .title(title)
                    .description(description)
                    .build();
            repository.createTodo(todo);
        } catch (Exception e) {
            throw new RuntimeException("Todo yaratishda hatolik");
        }
    }

    public Todo getTodoById(Long id) {
        try {
            return repository.getTodoById(id);
        } catch (Exception e) {
            throw new RuntimeException("Todo topilmadi: " + id);
        }
    }

    public List<Todo> getAll() {
        try {
            return repository.getAll();
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Todo Barchasini olishda hatolik bo'ldi");
        }
    }

    public void deleteTodo(Long id) {
        try {
            repository.deleteTodo(id);
        } catch (Exception e) {
            throw new RuntimeException("Todo o'chirishda hatolik");
        }
    }

}
