package es.ignacio.auditoria;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;
@RestController
@RequestMapping("/api")
public class TareaController {
    private final TareaService servicio;
    private final RegistroAuditoria registro;
    public TareaController(TareaService servicio, RegistroAuditoria registro) {
        this.servicio = servicio; this.registro = registro;
    }
    @PostMapping("/tareas")
    @ResponseStatus(HttpStatus.CREATED)
    public TareaService.Tarea crear(@RequestBody Map<String, String> cuerpo) {
        return servicio.crear(cuerpo.get("titulo"));
    }
    @GetMapping("/tareas")
    public List<TareaService.Tarea> listar() { return servicio.listar(); }
    @GetMapping("/auditoria")
    public List<RegistroAuditoria.Entrada> auditoria() { return registro.entradas(); }
    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, String> error(IllegalArgumentException e) {
        return Map.of("error", e.getMessage());
    }
}
