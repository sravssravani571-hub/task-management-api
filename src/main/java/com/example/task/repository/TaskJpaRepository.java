package com.example.task.repository;

import com.example.task.model.Task;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface TaskJpaRepository extends JpaRepository<Task,Integer> {

}
