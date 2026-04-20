package com.example.myapp.service;

import com.example.myapp.model.Task;
import com.example.myapp.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    private TaskRepository repo ;

    public TaskService(TaskRepository repo){
        this.repo = repo;
    }
    public List<Task> getALLTasks(){
        return repo.findAll();
    }
    public Task createTask(Task task){
        return repo.save(task);
    }
    public void deleteTask(Long id){
        repo.deleteById(id);
    }
    public Task updateTask(Long id, Task updatedTask) {
        Task task = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        task.setTitle(updatedTask.getTitle());
        task.setCompleted(updatedTask.isCompleted());

        return repo.save(task);
    }
}