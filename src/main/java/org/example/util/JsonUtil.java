package org.example.util;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import org.example.model.Task;

import java.io.*;
import java.lang.reflect.Type;
import java.util.*;

public class JsonUtil {
    private static final Gson gson = new Gson();

    private static void ensureFileExists(String filePath) {
        File file = new File(filePath);
        if (!file.exists()) {
            try {
                file.getParentFile().mkdirs();
                file.createNewFile();
                try (FileWriter writer = new FileWriter(file)) {
                    writer.write("[]");
                }
                System.out.println("Created new File " + file.getAbsolutePath());
            } catch (IOException e) {
                System.out.println("Error while creating the file " + e.getMessage());
            }
        }
    }


    //read tasks from the json file
    public static List<Task> readTasks(String filePath) {

        ensureFileExists(filePath);
        try (Reader reader = new FileReader(filePath)) {
            Type taskListType = new TypeToken<List<Task>>() {
            }.getType();
            List<Task> tasks = gson.fromJson(reader, taskListType);
            return tasks != null ? tasks : new ArrayList<>();
        } catch (IOException e) {
            System.err.println(" Error reading file: " + e.getMessage());
            return new ArrayList<>();
        } catch (Exception e) {
            System.err.println(" Unexpected error: " + e.getMessage());
            return new ArrayList<>();

        }

    }
    // Write tasks to JSON file
    public static void writeTasks(List<Task> tasks, String filePath) {
        ensureFileExists(filePath);
        try (Writer writer = new FileWriter(filePath)) {
            gson.toJson(tasks, writer);
        } catch (IOException e) {
            System.err.println(" Error writing file: " + e.getMessage());
        }
    }
}