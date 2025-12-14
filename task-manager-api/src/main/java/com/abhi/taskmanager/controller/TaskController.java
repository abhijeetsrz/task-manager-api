package com.abhi.taskmanager.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.abhi.taskmanager.model.Task;
import com.abhi.taskmanager.service.TaskService;


@RestController
@RequestMapping("/api/tasks")
public class TaskController {
	
	@Autowired
	private TaskService taskService;
	
	// CREATE
	@PostMapping
	public Task createTask(@RequestBody Task task){
		return taskService.createTask(task);
	}
	
	//GET ALL
	@GetMapping
	public List<Task> getAllTasks(){
		return taskService.getAllTasks();
	}
	
	//GET BY ID
	@GetMapping("/{id}")
	public Task getTaskById(@PathVariable Long id) {
		return taskService.getTaskById(id);
	}
	
	//UPDATE
	@PutMapping("/{id}")
	public Task updateTask(@PathVariable Long id, @RequestBody Task updatedTask) {
		return taskService.updateTask(id, updatedTask);
	}
	
	//DELETE
	@DeleteMapping("/{id}")
	public String deleteTask(@PathVariable Long id) {
		taskService.deleteTask(id);
		return "Task with ID" + id + "has been deleted.";
	}
}
