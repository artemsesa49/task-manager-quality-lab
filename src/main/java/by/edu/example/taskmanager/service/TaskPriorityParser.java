package by.edu.example.taskmanager.service;

import by.edu.example.taskmanager.exception.InvalidTaskPriorityException;
import by.edu.example.taskmanager.model.TaskPriority;
import org.springframework.stereotype.Component;

import java.util.Locale;

/** Разбирает текстовое значение приоритета задачи. */
@Component
public class TaskPriorityParser {
    public TaskPriority parse(String rawValue) {
        if (rawValue == null) return null;
        try {
            return TaskPriority.valueOf(rawValue.trim().toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException ex) {
            throw new InvalidTaskPriorityException(rawValue, ex);
        }
    }
}
