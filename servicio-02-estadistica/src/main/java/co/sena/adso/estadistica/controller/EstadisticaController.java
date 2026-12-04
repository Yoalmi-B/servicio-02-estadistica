package co.sena.adso.estadistica.controller;
import co.sena.adso.estadistica.dto.*;
import co.sena.adso.estadistica.error.ApiException;
import co.sena.adso.estadistica.service.EstadisticaService;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/estadistica")
public class EstadisticaController {
 private final EstadisticaService service;
 public EstadisticaController(EstadisticaService service) { this.service=service; }
 @PostMapping("/resumen") public ResumenResponse resumen(@RequestBody(required=false) ResumenRequest request) {
  if(request==null) throw new ApiException("SOLICITUD_INVALIDA","Se requiere un cuerpo JSON.");
  return service.resumen(request.valores());
 }
 @PostMapping("/desviacion") public DesviacionResponse desviacion(@RequestBody(required=false) DesviacionRequest request) {
  if(request==null) throw new ApiException("SOLICITUD_INVALIDA","Se requiere un cuerpo JSON.");
  if(request.valores()==null || request.tipo()==null) throw new ApiException("SOLICITUD_INVALIDA","Los campos valores y tipo son obligatorios.");
  return service.desviacion(request.valores(),request.tipo());
 }
}
