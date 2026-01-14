package com.app.myKeep.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.myKeep.dto.TaskDto;
import com.app.myKeep.models.Task;
import com.app.myKeep.service.KeepService;

import jakarta.validation.Valid;

@RestController	
@RequestMapping("/myKeep/api")
@CrossOrigin(origins = "*")
public class KeepController {
	
	@Autowired
	private final KeepService keepService;
	
	public KeepController(KeepService keepService) {
       this.keepService=keepService;
	}
	
	@GetMapping
	public ResponseEntity<List<Task>> getAllTasks() {
		List<Task> allTask= keepService.getAllTasks();
		return   ResponseEntity.status(200).body(allTask);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Task> getTaskById(@PathVariable Long id) {
		return keepService.getTaskById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
	}
	
	@PostMapping
	public ResponseEntity<TaskDto> createTask(@Valid @RequestBody TaskDto task){
		TaskDto returnDto= keepService.createTask(task);
		return ResponseEntity.status(201).body(returnDto);	
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Boolean> delTask(@PathVariable Long id){
		
		if( keepService.deleteTask(id)) {
			return ResponseEntity.status(HttpStatus.OK).body(true);
		}
		
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(false);
	}
	
	
	@PutMapping("/{id}")
	public ResponseEntity<Task> update(@PathVariable Long id, @Valid @RequestBody TaskDto task){
		return ResponseEntity.ok(keepService.update(id, task));
	}
	
	
	}
