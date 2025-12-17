package com.example.springboot.controller;

import com.example.springboot.model.TaskModel;
import com.example.springboot.service.TaskService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate; // Измените на LocalDate
import java.util.List;

@Controller
public class TaskController {
    TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping("/tasks")
    public String listTasks(Model model) {
        model.addAttribute("tasks", taskService.findAll());
        return "tasks";
    }

    @GetMapping("/task/new")
    public String newTask(Model model) {
        model.addAttribute("taskModel", new TaskModel());
        return "task-form";
    }
    @GetMapping("/task/delete/{id}")
    public String deleteTask(@PathVariable("id") Long id) {
        taskService.deleteById(id);
        return "redirect:/tasks";
    }

    @GetMapping("/task/edit/{id}")
    public String editTask(@PathVariable("id") Long id, Model model) {
        TaskModel task = taskService.findById(id);
        if (task == null) {
            return "redirect:/tasks";
        }
        model.addAttribute("taskModel", task);
        return "task-form";
    }

    @PostMapping("/task/save")
    public String saveTask(@ModelAttribute("taskModel") TaskModel taskModel) {
        taskService.save(taskModel); // сервис сам конвертирует в Task и сохраняет
        return "redirect:/tasks";
    }



    @PostMapping("/task/filter")
    public String filterTasks(@RequestParam("completed") boolean isCompleted, Model model) {
        List<TaskModel> filteredTasks = taskService.findbyCompleted(isCompleted);
        model.addAttribute("tasks", filteredTasks);
        return "tasks";
    }

    // Новый метод для фильтрации по дате - исправьте на LocalDate
    @PostMapping("/task/filter-by-date")
    public String filterTasksByDate(
            @RequestParam("startDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate, // Измените на ISO.DATE
            @RequestParam("endDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate, // Измените на ISO.DATE
            @RequestParam(value = "completed", required = false) Boolean completed,
            Model model) {

        List<TaskModel> filteredTasks;

        if (completed != null) {
            // Фильтрация по дате и статусу выполнения
            filteredTasks = taskService.findByDueDateBetweenAndCompleted(startDate, endDate, completed);
        } else {
            // Фильтрация только по дате
            filteredTasks = taskService.findByDueDateBetween(startDate, endDate);
        }

        model.addAttribute("tasks", filteredTasks);
        model.addAttribute("startDate", startDate);
        model.addAttribute("endDate", endDate);
        model.addAttribute("completed", completed);
        return "tasks";
    }

    // Форма для фильтрации по дате - исправьте на LocalDate
    @GetMapping("/task/filter-by-date")
    public String showFilterByDateForm(Model model) {
        // Устанавливаем текущую дату как значения по умолчанию
        LocalDate now = LocalDate.now(); // Измените на LocalDate
        model.addAttribute("startDate", now.minusDays(7)); // последние 7 дней
        model.addAttribute("endDate", now.plusDays(30)); // следующие 30 дней
        return "date-filter-form";
    }
    @GetMapping("/")
    public String redirectToTasks() {
        return "redirect:/tasks";
    }
}