package org.example.service;

import org.example.model.Task;
import org.example.util.JsonUtil;
import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TaskService {

    private final String filePath;
    private final List<Task> tasks;
    private static final Logger logger = LoggerFactory.getLogger(TaskService.class);

    // Constructor
    public TaskService(String filePath) {
        this.filePath = filePath;
        this.tasks = JsonUtil.readTasks(filePath); // Load tasks from JSON
    }

    // Add a new task
    public void addTask(String title, String dueDate) {
        Task task = new Task(title, dueDate);
        tasks.add(task);
        JsonUtil.writeTasks(tasks, filePath);
        logger.info("Added task: {}", task);
    }

    // List all tasks
    public void listTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks available.");
        } else {
            tasks.forEach(System.out::println);
        }
    }

    // Mark a task as completed
    public boolean markAsDone(int id) {
        for (Task task : tasks) {
            if (task.getId() == id) {
                if (!task.isCompleted()) {
                    task.setCompleted(true);
                    JsonUtil.writeTasks(tasks, filePath);
                    logger.info("Marked task as completed: {}", task);
                    return true;
                } else {
                    System.out.println("Task is already completed.");
                    return false;
                }
            }
        }
        System.out.println("Task with ID " + id + " not found.");
        return false;
    }

    // Delete a task by ID
    public boolean deleteTask(int id) {
        Iterator<Task> iterator = tasks.iterator();
        while (iterator.hasNext()) {
            Task task = iterator.next();
            if (task.getId() == id) {
                iterator.remove();
                JsonUtil.writeTasks(tasks, filePath);
                logger.info("Deleted task: {}", task);
                return true;
            }
        }
        System.out.println("Task with ID " + id + " not found.");
        return false;
    }

    // Get all tasks
    public List<Task> getTasks() {
        return new ArrayList<>(tasks); // Return a copy
    }
}
