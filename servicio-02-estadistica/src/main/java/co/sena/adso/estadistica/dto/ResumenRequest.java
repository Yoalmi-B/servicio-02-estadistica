package co.sena.adso.estadistica.dto;
import java.math.BigDecimal;
import java.util.List;
public record ResumenRequest(List<BigDecimal> valores) { }
