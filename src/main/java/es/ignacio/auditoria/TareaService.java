package es.ignacio.auditoria;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;
@Service
public class TareaService {
    public record Tarea(long id, String titulo, boolean completada) {}
    private final List<Tarea> tareas = new CopyOnWriteArrayList<>();
    private final AtomicLong siguienteId = new AtomicLong(1);
    @Auditable(accion = "crear-tarea")
    public Tarea crear(String titulo) {
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("El título es obligatorio");
        }
        Tarea tarea = new Tarea(siguienteId.getAndIncrement(), titulo.trim(), false);
        tareas.add(tarea);
        return tarea;
    }
    @Auditable(accion = "completar-tarea")
    public Tarea completar(long id) {
        for (int i = 0; i < tareas.size(); i++) {
            if (tareas.get(i).id() == id) {
                Tarea completada = new Tarea(id, tareas.get(i).titulo(), true);
                tareas.set(i, completada);
                return completada;
            }
        }
        throw new IllegalArgumentException("No existe la tarea " + id);
    }
    public List<Tarea> listar() { return List.copyOf(tareas); }
}
