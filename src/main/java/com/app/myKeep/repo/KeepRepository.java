package com.app.myKeep.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.app.myKeep.models.Task;

@Repository
public interface KeepRepository  extends JpaRepository<Task,Long>{
	
	public List<Task> findAllByOrderByCreatedAtDesc();
	

}
