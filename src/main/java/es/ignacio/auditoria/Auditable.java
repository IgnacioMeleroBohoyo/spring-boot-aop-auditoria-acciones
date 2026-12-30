package es.ignacio.auditoria;
import java.lang.annotation.*;
/** Marca un método para que el aspecto de auditoría registre su ejecución. */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface Auditable {
    String accion();
}
