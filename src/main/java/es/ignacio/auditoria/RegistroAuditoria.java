package es.ignacio.auditoria;
import org.springframework.stereotype.Component;
import java.time.Instant;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
@Component
public class RegistroAuditoria {
    public record Entrada(String accion, String metodo, boolean correcto, long duracionMs, Instant instante) {}
    private final List<Entrada> entradas = new CopyOnWriteArrayList<>();
    public void registrar(Entrada entrada) { entradas.add(entrada); }
    public List<Entrada> entradas() { return List.copyOf(entradas); }
    public void limpiar() { entradas.clear(); }
}
