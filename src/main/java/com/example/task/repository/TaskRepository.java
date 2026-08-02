package com.example.task.repository;
import com.example.task.model.Task;

import java.util.*;

public interface TaskRepository {

    ArrayList<Task> getTasks();
    Task getTaskById(int id);
    Task addTask(Task task);
    Task updateTask(int id,Task task);
    void deleteTask(int id);

}