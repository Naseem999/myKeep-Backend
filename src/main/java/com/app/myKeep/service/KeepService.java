package com.app.myKeep.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.app.myKeep.constants.TaskStatus;
import com.app.myKeep.dto.TaskDto;
import com.app.myKeep.models.Task;
import com.app.myKeep.repo.KeepRepository;

import jakarta.persistence.EntityNotFoundException;
import lombok.Data;

@Service
@Data
public class KeepService {

	private final KeepRepository keepRepository;

	public KeepService(KeepRepository keepRepository) {
		this.keepRepository = keepRepository;
	}

	public List<Task> getAllTasks() {
		return keepRepository.findAllByOrderByCreatedAtDesc();
	}

	public Optional<Task> getTaskById(Long id) {
		return keepRepository.findById(id);
	}

	public TaskDto createTask(TaskDto task) {
		Task newTask = new Task();
		TaskDto returnDto = new TaskDto();

		newTask.setName(task.getName());
		newTask.setStatus(TaskStatus.ACTIVE);
        newTask.setColor(task.getColor());
        newTask.setIsPinned(task.getIsPinned());
       
		Task createdTask = keepRepository.save(newTask);

		returnDto.setId(createdTask.getId());
		returnDto.setName(createdTask.getName());
		returnDto.setStatus(createdTask.getStatus());
		returnDto.setColor(createdTask.getColor());
		returnDto.setIsPinned(createdTask.getIsPinned());
		returnDto.setCreatedAt(createdTask.getCreatedAt());
		returnDto.setUpdatedAt(createdTask.getUpdatedAt());

		return returnDto;

	}

	public Boolean deleteTask(Long id) {

		Optional<Task> taskToDel = keepRepository.findById(id);

		if (taskToDel.isPresent()) {
			keepRepository.deleteById(id);
			return true;
		}

		return false;
	}

	public Task update(Long id, TaskDto newItem) {
		return keepRepository.findById(id).map(exsistingItem-> {
			exsistingItem.setName(newItem.getName()); 
		    exsistingItem.setStatus(newItem.getStatus());
		    exsistingItem.setIsPinned(newItem.getIsPinned());
		    
		    return keepRepository.save(exsistingItem);
		   }).orElseThrow(()-> new EntityNotFoundException("Task not found"));
    	
    }

}
