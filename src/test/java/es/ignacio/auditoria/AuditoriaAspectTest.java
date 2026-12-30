package es.ignacio.auditoria;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
@SpringBootTest
@AutoConfigureMockMvc
class AuditoriaAspectTest {
    @Autowired TareaService servicio;
    @Autowired RegistroAuditoria registro;
    @Autowired MockMvc mockMvc;
    @BeforeEach
    void limpiar() { registro.limpiar(); }
    @Test
    void crearTareaQuedaAuditado() {
        servicio.crear("Repasar Spring AOP");
        assertThat(registro.entradas()).hasSize(1);
        assertThat(registro.entradas().get(0).accion()).isEqualTo("crear-tarea");
        assertThat(registro.entradas().get(0).correcto()).isTrue();
    }
    @Test
    void unErrorSeRegistraYSePropaga() {
        assertThatThrownBy(() -> servicio.crear("  "))
            .isInstanceOf(IllegalArgumentException.class);
        assertThat(registro.entradas()).hasSize(1);
        assertThat(registro.entradas().get(0).correcto()).isFalse();
    }
    @Test
    void laAuditoriaSeConsultaPorHttp() throws Exception {
        mockMvc.perform(post("/api/tareas").contentType(MediaType.APPLICATION_JSON)
                .content("{\"titulo\":\"Preparar la entrevista\"}"))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.titulo").value("Preparar la entrevista"));
        mockMvc.perform(get("/api/auditoria"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$[0].accion").value("crear-tarea"))
            .andExpect(jsonPath("$[0].correcto").value(true));
    }
}
