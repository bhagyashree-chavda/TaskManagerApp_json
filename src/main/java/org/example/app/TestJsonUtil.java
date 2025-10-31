package org.example.app;

import org.example.model.Task;
import org.example.util.JsonUtil;

import java.util.*;

public class TestJsonUtil {
    public static void main(String[] args) {
        String path = "data/tasks.json";

        List<Task> tasks = new ArrayList<>();
        tasks.add(new Task("Learn Gson", "2025-11-05"));
        tasks.add(new Task("Build Task Manager", "2025-11-10"));

        JsonUtil.writeTasks(tasks, path);
        System.out.println("✅ Tasks written successfully!");

        List<Task> loaded = JsonUtil.readTasks(path);
        System.out.println("📄 Loaded tasks:");
        loaded.forEach(System.out::println);
    }
}
