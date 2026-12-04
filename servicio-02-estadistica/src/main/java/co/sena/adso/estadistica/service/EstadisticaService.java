package co.sena.adso.estadistica.service;
import co.sena.adso.estadistica.dto.*;
import co.sena.adso.estadistica.error.ApiException;
import org.springframework.stereotype.Service;
import java.math.*;
import java.util.*;
@Service
public class EstadisticaService {
 private static final int MAX=1000;
 private static final RoundingMode ROUNDING=RoundingMode.HALF_UP;
 public ResumenResponse resumen(List<BigDecimal> valores) {
  validarLista(valores);
  List<BigDecimal> ordenados=new ArrayList<>(valores); ordenados.sort(Comparator.naturalOrder());
  BigDecimal suma=valores.stream().reduce(BigDecimal.ZERO, BigDecimal::add);
  BigDecimal media=suma.divide(BigDecimal.valueOf(valores.size()),2,ROUNDING);
  int n=ordenados.size(); BigDecimal mediana;
  if(n%2==1) mediana=ordenados.get(n/2).setScale(2,ROUNDING);
  else mediana=ordenados.get(n/2-1).add(ordenados.get(n/2)).divide(BigDecimal.valueOf(2),2,ROUNDING);
  return new ResumenResponse(n,media,mediana,ordenados.get(0),ordenados.get(n-1));
 }
 public DesviacionResponse desviacion(List<BigDecimal> valores,String tipo) {
  validarLista(valores);
  if(tipo==null || !(tipo.equals("POBLACIONAL") || tipo.equals("MUESTRAL"))) throw new ApiException("TIPO_INVALIDO","El tipo debe ser POBLACIONAL o MUESTRAL.");
  int n=valores.size();
  if(tipo.equals("MUESTRAL") && n==1) throw new ApiException("DATOS_INSUFICIENTES","Se necesitan al menos dos valores para la desviación muestral.");
  BigDecimal media=valores.stream().reduce(BigDecimal.ZERO,BigDecimal::add).divide(BigDecimal.valueOf(n),MathContext.DECIMAL128);
  BigDecimal sumaCuadrados=BigDecimal.ZERO;
  for(BigDecimal v:valores) { BigDecimal d=v.subtract(media); sumaCuadrados=sumaCuadrados.add(d.multiply(d)); }
  BigDecimal divisor=BigDecimal.valueOf(tipo.equals("POBLACIONAL")?n:n-1);
  BigDecimal varianzaCompleta=sumaCuadrados.divide(divisor,MathContext.DECIMAL128);
  BigDecimal desviacionCompleta=varianzaCompleta.sqrt(MathContext.DECIMAL128);
  return new DesviacionResponse(varianzaCompleta.setScale(4,ROUNDING),desviacionCompleta.setScale(4,ROUNDING));
 }
 private void validarLista(List<BigDecimal> valores) {
  if(valores==null) throw new ApiException("SOLICITUD_INVALIDA","El campo valores es obligatorio.");
  if(valores.isEmpty()) throw new ApiException("LISTA_VACIA","La lista debe contener al menos un valor.");
  if(valores.size()>MAX) throw new ApiException("DEMASIADOS_VALORES","La lista no puede contener más de 1000 valores.");
  if(valores.stream().anyMatch(Objects::isNull)) throw new ApiException("SOLICITUD_INVALIDA","La lista no puede contener valores nulos.");
 }
}
