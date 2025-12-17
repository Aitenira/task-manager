package com.example.springboot.repository;

import com.example.springboot.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate; // Измените с LocalDateTime на LocalDate
import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findAllByCompleted(boolean isCompleted);
    List<Task> findAllByCompletedAndDescriptionAndId(boolean isCompleted, String description, long id);

    // Исправьте методы - используйте LocalDate вместо LocalDateTime
    List<Task> findByDueDateBetween(LocalDate startDate, LocalDate endDate);
    List<Task> findByDueDateBetweenAndCompleted(LocalDate startDate, LocalDate endDate, boolean completed);
}