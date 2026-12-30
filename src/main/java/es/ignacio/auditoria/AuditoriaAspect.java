package es.ignacio.auditoria;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;
import java.time.Instant;
/**
 * Aspecto transversal: envuelve cualquier método anotado con @Auditable,
 * mide cuánto tarda y registra si terminó bien o con error, sin tocar el
 * código de negocio. Si el método lanza una excepción, se registra y se
 * vuelve a lanzar tal cual.
 */
@Aspect
@Component
public class AuditoriaAspect {
    private final RegistroAuditoria registro;
    public AuditoriaAspect(RegistroAuditoria registro) { this.registro = registro; }
    @Around("@annotation(auditable)")
    public Object auditar(ProceedingJoinPoint punto, Auditable auditable) throws Throwable {
        long inicio = System.nanoTime();
        boolean correcto = true;
        try {
            return punto.proceed();
        } catch (Throwable error) {
            correcto = false;
            throw error;
        } finally {
            long duracionMs = (System.nanoTime() - inicio) / 1_000_000;
            registro.registrar(new RegistroAuditoria.Entrada(
                auditable.accion(), punto.getSignature().toShortString(), correcto, duracionMs, Instant.now()));
        }
    }
}
