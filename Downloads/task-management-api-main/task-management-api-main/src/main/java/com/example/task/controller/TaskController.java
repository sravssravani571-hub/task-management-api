package com.example.task.controller;
import com.example.task.service.TaskService;

import java.util.ArrayList;
import com.example.task.model.Task;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;




@RestController

public class TaskController {

    @Autowired
    private TaskService taskService;


    

     @GetMapping("/tasks")
    public ArrayList<Task> getTasks() {
        return taskService.getTasks();
    }
    
    @GetMapping("/tasks/{id}")
    public Task getTaskById(@PathVariable int id) {
        return taskService.getTaskById(id);
    }

    @PostMapping("/tasks")
    public Task addTask(@RequestBody Task task) {
        //TODO: process POST request
        
        return taskService.addTask(task);
    }
    @PutMapping("/tasks/{id}")
    public Task updateTask(@PathVariable int id, @RequestBody Task task) {
        //TODO: process PUT request
        
        return taskService.updateTask(id, task);
    }
    @DeleteMapping("/tasks/{id}")
    public void deleteTask(@PathVariable int id){
        taskService.deleteTask(id);
    }

    
}