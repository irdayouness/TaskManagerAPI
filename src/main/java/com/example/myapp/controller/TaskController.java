package com.example.myapp.controller;

import com.example.myapp.model.Task;
import com.example.myapp.service.TaskService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    private TaskService service;
    public TaskController(TaskService service) {
        this.service = service;
    }
    @GetMapping
    public List<Task> getAll(){
        return service.getALLTasks();
    }
    @PostMapping
    public Task create(@RequestBody Task task){
        return service.createTask(task);
    }
    @DeleteMapping("/{id}")
    public void dalete(@PathVariable Long id){
        service.deleteTask(id);
    }


}