package com.example.taskmanager.repository;

import com.example.taskmanager.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

/**
 * Repository interface for Task entity.
 * Extends JpaRepository to inherit standard CRUD operations.
 * Custom queries are defined using JPQL for portability.
 */
@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

    /**
     * Finds all tasks matching a given status.
     *
     * @param status the status to filter by
     * @return list of matching tasks
     */
    List<Task> findByStatus(Task.Status status);

    /**
     * Finds all tasks matching a given priority.
     *
     * @param priority the priority level to filter by
     * @return list of matching tasks
     */
    List<Task> findByPriority(Task.Priority priority);

    /**
     * Finds tasks whose due date is on or before the given date.
     * Useful for overdue task detection.
     *
     * @param date cutoff date
     * @return list of tasks due on or before the date
     */
    List<Task> findByDueDateLessThanEqual(LocalDate date);

    /**
     * Searches tasks by title keyword (case-insensitive).
     *
     * @param keyword the search keyword
     * @return list of matching tasks
     */
    @Query("SELECT t FROM Task t WHERE LOWER(t.title) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Task> searchByTitleKeyword(@Param("keyword") String keyword);

    /**
     * Counts tasks grouped by status.
     * Returns [status, count] pairs.
     */
    @Query("SELECT t.status, COUNT(t) FROM Task t GROUP BY t.status")
    List<Object[]> countByStatus();
}
