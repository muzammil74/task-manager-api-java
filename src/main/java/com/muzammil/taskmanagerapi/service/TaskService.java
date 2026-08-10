package com.muzammil.taskmanagerapi.service;

import com.muzammil.taskmanagerapi.exception.TaskNotFoundException;
import com.muzammil.taskmanagerapi.model.Task;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class TaskService {

    private final List<Task> tasks = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong();

    public List<Task> getAllTasks() {
        return tasks;
    }

    public Task addTask(Task task) {
        task.setId(idCounter.incrementAndGet());
        tasks.add(task);
        return task;
    }

    public Task getTaskById(Long id) {
        return tasks.stream()
                .filter(t -> t.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new TaskNotFoundException(id));
    }

    public Task updateTask(Long id, Task updatedTask) {
        Task existing = getTaskById(id);   // reuses the lookup above, throws if not found
        existing.setTitle(updatedTask.getTitle());
        existing.setCompleted(updatedTask.isCompleted());
        return existing;
    }

    public void deleteTask(Long id) {
        Task existing = getTaskById(id);   // ensures it exists before removing, throws if not
        tasks.remove(existing);
    }
}