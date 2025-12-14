package com.abhi.taskmanager.service;

import java.util.List;
import com.abhi.taskmanager.model.Task;

public interface TaskService {
	
	Task createTask(Task task);
	List<Task> getAllTasks();
	Task getTaskById(Long id);
	Task updateTask(Long id, Task taskDetails);
	void deleteTask(Long id);
}
