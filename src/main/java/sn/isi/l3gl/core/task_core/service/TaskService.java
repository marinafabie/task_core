package sn.isi.l3gl.core.task_core.service;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sn.isi.l3gl.core.task_core.entity.Task;
import sn.isi.l3gl.core.task_core.enumeration.Status;
import sn.isi.l3gl.core.task_core.repository.TaskRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService {
    private final TaskRepository taskRepository;


    // 0.0.1-SNAPSHOT
    public Task createTask(Task task) {
        task.setStatus(Status.TODO);
        return taskRepository.save(task);
    }

    // 0.1.0-SNAPSHOT
    public List<Task> listTasks() {
        return taskRepository.findAll();
    }

    // 0.2.0-SNAPSHOT
    public Task updateStatus(Long id, Status status) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));
        task.setStatus(status);
        return taskRepository.save(task);
    }

    // 0.3.0-SNAPSHOT
    public long countCompletedTasks() {
        return taskRepository.findAll()
                .stream()
                .filter(t -> t.getStatus() == Status.DONE)
                .count();
    }
}
