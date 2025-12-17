package com.example.springboot.service;

import com.example.springboot.entity.Task;
import com.example.springboot.model.TaskModel;
import com.example.springboot.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate; // Измените на LocalDate
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    @Autowired
    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    // Получить все задачи
    public List<TaskModel> findAll() {
        return taskRepository.findAll().stream()
                .map(this::convertToModel)
                .collect(Collectors.toList());
    }

    // Фильтрация по статусу выполнения
    public List<TaskModel> findbyCompleted(boolean isCompleted) {
        return taskRepository.findAllByCompleted(isCompleted).stream()
                .map(this::convertToModel)
                .collect(Collectors.toList());
    }

    // Фильтрация по промежутку дат - исправьте на LocalDate
    public List<TaskModel> findByDueDateBetween(LocalDate startDate, LocalDate endDate) {
        return taskRepository.findByDueDateBetween(startDate, endDate).stream()
                .map(this::convertToModel)
                .collect(Collectors.toList());
    }

    // Фильтрация по промежутку дат и статусу выполнения - исправьте на LocalDate
    public List<TaskModel> findByDueDateBetweenAndCompleted(LocalDate startDate, LocalDate endDate, boolean completed) {
        return taskRepository.findByDueDateBetweenAndCompleted(startDate, endDate, completed).stream()
                .map(this::convertToModel)
                .collect(Collectors.toList());
    }

    // Найти задачу по ID
    public TaskModel findById(Long id) {
        Task task = taskRepository.findById(id).orElse(null);
        return convertToModel(task);
    }

    // Сохранить задачу
    public Task save(TaskModel task) {
        Task entity = convertToEntity(task);
        return taskRepository.save(entity);
    }

    // Удалить задачу по ID
    public void deleteById(Long id) {
        taskRepository.deleteById(id);
    }

    // Конвертация из Entity в Model
    private TaskModel convertToModel(Task task) {
        if (task == null) {
            return null;
        }

        return TaskModel.builder()
                .id(task.getId())
                .name(task.getName())
                .description(task.getDescription())
                .dueDate(task.getDueDate())
                .completed(task.isCompleted())
                .build();
    }

    // Конвертация из Model в Entity
    private Task convertToEntity(TaskModel taskModel) {
        if (taskModel == null) {
            return null;
        }

        return Task.builder()
                .id(taskModel.getId())
                .name(taskModel.getName())
                .description(taskModel.getDescription())
                .dueDate(taskModel.getDueDate())
                .completed(taskModel.isCompleted())
                .build();
    }
}