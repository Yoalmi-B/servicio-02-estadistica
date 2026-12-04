package co.sena.adso.estadistica.dto;
import java.math.BigDecimal;
import java.util.List;
public record DesviacionRequest(List<BigDecimal> valores, String tipo) { }
