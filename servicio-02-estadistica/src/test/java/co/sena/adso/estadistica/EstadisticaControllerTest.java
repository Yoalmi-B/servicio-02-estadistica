package co.sena.adso.estadistica;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@SpringBootTest @AutoConfigureMockMvc
class EstadisticaControllerTest {
 @Autowired MockMvc mvc;
 @Test void resumenCalculaMediaYMedianaParComoPromedio() throws Exception {
  mvc.perform(post("/api/estadistica/resumen").contentType(MediaType.APPLICATION_JSON).content("{\"valores\":[4,1,3,2]}")).andExpect(status().isOk()).andExpect(jsonPath("$.cantidad").value(4)).andExpect(jsonPath("$.media").value(2.5)).andExpect(jsonPath("$.mediana").value(2.5)).andExpect(jsonPath("$.minimo").value(1)).andExpect(jsonPath("$.maximo").value(4)).andExpect(jsonPath("$.compatibilidad").doesNotExist());
 }
 @Test void resumenMedianaImpar() throws Exception { mvc.perform(post("/api/estadistica/resumen").contentType(MediaType.APPLICATION_JSON).content("{\"valores\":[9,1,5]}")).andExpect(status().isOk()).andExpect(jsonPath("$.mediana").value(5.00)); }
 @Test void listaVaciaDevuelve400() throws Exception { mvc.perform(post("/api/estadistica/resumen").contentType(MediaType.APPLICATION_JSON).content("{\"valores\":[]}")).andExpect(status().isBadRequest()).andExpect(jsonPath("$.codigo").value("LISTA_VACIA")); }
 @Test void masDeMilValoresDevuelve400() throws Exception { StringBuilder b=new StringBuilder("{\"valores\":["); for(int i=0;i<1001;i++){if(i>0)b.append(',');b.append('1');} b.append("]}"); mvc.perform(post("/api/estadistica/resumen").contentType(MediaType.APPLICATION_JSON).content(b.toString())).andExpect(status().isBadRequest()).andExpect(jsonPath("$.codigo").value("DEMASIADOS_VALORES")); }
 @Test void desviacionPoblacional() throws Exception { mvc.perform(post("/api/estadistica/desviacion").contentType(MediaType.APPLICATION_JSON).content("{\"valores\":[2,4,4,4,5,5,7,9],\"tipo\":\"POBLACIONAL\"}")).andExpect(status().isOk()).andExpect(jsonPath("$.varianza").value(4.0)).andExpect(jsonPath("$.desviacion").value(2.0)); }
 @Test void muestraConUnDatoEsInsuficiente() throws Exception { mvc.perform(post("/api/estadistica/desviacion").contentType(MediaType.APPLICATION_JSON).content("{\"valores\":[5],\"tipo\":\"MUESTRAL\"}")).andExpect(status().isBadRequest()).andExpect(jsonPath("$.codigo").value("DATOS_INSUFICIENTES")); }
 @Test void tipoDesconocidoEsInvalido() throws Exception { mvc.perform(post("/api/estadistica/desviacion").contentType(MediaType.APPLICATION_JSON).content("{\"valores\":[1,2],\"tipo\":\"OTRO\"}")).andExpect(status().isBadRequest()).andExpect(jsonPath("$.codigo").value("TIPO_INVALIDO")); }
 @Test void jsonMalFormadoDevuelveSolicitudInvalida() throws Exception { mvc.perform(post("/api/estadistica/resumen").contentType(MediaType.APPLICATION_JSON).content("{mal}")).andExpect(status().isBadRequest()).andExpect(jsonPath("$.codigo").value("SOLICITUD_INVALIDA")); }
}
