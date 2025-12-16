package my.hoty.genocide.api;

import my.hoty.genocide.service.CityApiClient;
import org.springframework.beans.TypeMismatchException;
import org.springframework.http.*;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.util.List;
import java.util.Map;

@ControllerAdvice
public class ApiExceptionHandler {
    @ExceptionHandler(CityApiClient.NotFound.class)
    public ResponseEntity<Map<String,Object>> nf() {
        return ResponseEntity.status(404).body(Map.of(
                "status",404,"error","Not Found","message","Не найдено","details", List.of()
        ));
    }

    @ExceptionHandler(CityApiClient.BadReq.class)
    public ResponseEntity<Map<String,Object>> br(CityApiClient.BadReq ex) {
        return ResponseEntity.badRequest().body(Map.of(
                "status",400,"error","Bad Request","message",ex.getMessage(),"details", List.of()
        ));
    }

    @ExceptionHandler({
            MethodArgumentTypeMismatchException.class,
            TypeMismatchException.class,
            HttpMessageNotReadableException.class,
            IllegalArgumentException.class
    })
    public ResponseEntity<Map<String, Object>> handleSpringBadRequest(Exception ex) {
        return ResponseEntity.badRequest().body(Map.of(
                "status", 400,
                "error", "Bad Request",
                "message", "Некорректные параметры запроса",
                "details", List.of(ex.getMessage())
        ));
    }

}
