package uz.salikhdev.todoinfinity.model;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Todo {
    private Long id;
    private String title;
    private String description;
    private Boolean done;
    private LocalDateTime createAt;
    private LocalDateTime deleteAt;
}
