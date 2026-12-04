package co.sena.adso.estadistica.error;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
@RestControllerAdvice
public class GlobalExceptionHandler {
 @ExceptionHandler(ApiException.class)
 public ResponseEntity<ApiError> manejar(ApiException ex) { return ResponseEntity.badRequest().body(new ApiError(ex.getCodigo(), ex.getMessage())); }
 @ExceptionHandler(HttpMessageNotReadableException.class)
 public ResponseEntity<ApiError> manejarJsonInvalido(HttpMessageNotReadableException ex) { return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiError("SOLICITUD_INVALIDA", "El cuerpo JSON falta o contiene campos o tipos inválidos.")); }
}
