package com.abhi.it.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.abhi.it.entity.Task;

@Repository
public interface TaskRepo extends JpaRepository<Task, Integer> {
	@Query(value = "select *from Task where user_id=?1", nativeQuery = true)

	public List<Task> getAllTask(Integer id);
}
