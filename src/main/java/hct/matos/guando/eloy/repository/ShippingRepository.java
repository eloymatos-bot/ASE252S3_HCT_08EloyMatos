package pe.edu.vallegrande.practica;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Integer> {
    List<Task> findByActiveOrderByIdAsc(boolean active);
}
