package com.todoapp.repository;

import com.todoapp.model.Task;
import com.todoapp.model.TaskStatus;
import com.todoapp.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    
    List<Task> findByUser(User user);
    
    List<Task> findByUserAndStatus(User user, TaskStatus status);
    
    List<Task> findByUserAndCategory(User user, String category);
    
    List<Task> findByUserAndDueDateBetween(User user, LocalDateTime startDate, LocalDateTime endDate);
    
    @Query("SELECT t FROM Task t WHERE t.user = :user AND " +
           "(LOWER(t.title) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(t.description) LIKE LOWER(CONCAT('%', :keyword, '%')))")
    List<Task> searchByKeyword(@Param("user") User user, @Param("keyword") String keyword);
    
    @Query("SELECT t FROM Task t WHERE t.user = :user AND t.status != 'COMPLETED' AND t.dueDate < :now")
    List<Task> findOverdueTasks(@Param("user") User user, @Param("now") LocalDateTime now);
    
    @Query("SELECT t FROM Task t WHERE t.user = :user AND t.status != 'COMPLETED' AND " +
           "t.dueDate BETWEEN :now AND :reminderTime")
    List<Task> findTasksForReminder(@Param("user") User user, 
                                    @Param("now") LocalDateTime now, 
                                    @Param("reminderTime") LocalDateTime reminderTime);
    
    @Query("SELECT DISTINCT t.category FROM Task t WHERE t.user = :user")
    List<String> findDistinctCategoriesByUser(@Param("user") User user);
}
