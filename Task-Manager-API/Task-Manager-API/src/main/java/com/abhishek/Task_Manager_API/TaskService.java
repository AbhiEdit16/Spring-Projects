package com.abhishek.Task_Manager_API;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TaskService {

    private final List<Task> tasks=new ArrayList<>();

    public Task addTask(Task task){
        tasks.add(task);
        return task;
    }

    public List<Task> getAllTasks(){
        return this.tasks;
    }

    public Task getTasksById(long id){
        for (Task task : this.tasks){
            if(task.getId()==id){
                return task;
            }
        }
        return null;
    }

    public Task completeTask(long id){
        Task task=getTasksById(id);
        if(task!=null){
            task.setCompleted(true);
        }
        return task;
    }

}
