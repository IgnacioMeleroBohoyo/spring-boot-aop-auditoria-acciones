# Auditoría transversal con Spring AOP

Proyecto de práctica de Spring Boot que da un paso nuevo: registrar qué acciones se ejecutan (y si fallan) sin llenar el código de negocio de líneas de registro, usando Spring AOP.

## Qué hace

- Una anotación propia, `@Auditable(accion = "...")`, marca los métodos a auditar.
- `AuditoriaAspect` los envuelve con `@Around`: mide la duración, registra acción, método, instante y si terminó bien o con error, y vuelve a lanzar cualquier excepción tal cual.
- Servicio de tareas en memoria con `crear` y `completar` auditados.
- `POST /api/tareas` crea una tarea y `GET /api/auditoria` devuelve el registro de acciones.

## Qué paso nuevo da

Programación orientada a aspectos: separar una preocupación transversal (auditoría) del código de negocio, con anotaciones propias y proxies de Spring.

## Tecnologías

Java 21, Spring Boot 3.3, Spring AOP (AspectJ), Maven, JUnit 5, MockMvc.

## Cómo ejecutarlo

```bash
mvn test
mvn spring-boot:run
```
