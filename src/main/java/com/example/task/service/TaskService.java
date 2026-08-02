package com.example.task.service;
import com.example.task.repository.TaskJpaRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.*;
import com.example.task.model.Task;
import com.example.task.repository.TaskRepository;

@Service
public class TaskService implements TaskRepository{

    @Autowired
    private TaskJpaRepository taskJpaRepository;

    @Override
    public ArrayList<Task> getTasks(){
        List<Task> taskList = taskJpaRepository.findAll();
        return new ArrayList<>(taskList);
    }
    @Override
    public Task getTaskById(int id){
        try{
            Task task = taskJpaRepository.findById(id).get();
            return task;
        }catch(Exception e){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
    }
    @Override
    public Task addTask(Task task){
        return taskJpaRepository.save(task);
    }
    @Override
    public Task updateTask(int id, Task task){
        try{
            Task newTask = taskJpaRepository.findById(id).get();
             if(task.getTitle()!= null){
                newTask.setTitle(task.getTitle());
            }
            if(task.getDescription() != null){
                newTask.setDescription(task.getDescription());
            }
            if(task.getStatus()!= null){
                newTask.setStatus(task.getStatus());
            }
           
            return taskJpaRepository.save(newTask);
        }catch(Exception e){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
    }
    @Override
    public void deleteTask(int id){
        try{
            Task task = taskJpaRepository.findById(id).get();
            taskJpaRepository.delete(task);
        }catch(Exception e){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
    }

    

}
