package in.rustampoonia.resumebuilderapi.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,String>> handleValidationExceptions(MethodArgumentNotValidException ex){
       log.info("Inside global Exception handler - handling Validation Exception");
        // Map to store: fieldName -> errorMessage
        Map<String, String> errors = new HashMap<>();
        // Go through all validation errors one by one
        for (ObjectError objectError : ex.getBindingResult().getAllErrors()) {

            FieldError fieldError = (FieldError) objectError;   // cast to FieldError
            String fieldName = fieldError.getField();           // which field has error
            String errorMessage = fieldError.getDefaultMessage(); // message from @Valid/@NotBlank etc.

            errors.put(fieldName, errorMessage);
        }

        // Return 400 Bad Request with errors map as JSON
        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(ResourceExistsException.class)
    public ResponseEntity<Map<String,Object>> ResourceExistsException(ResourceExistsException ex){
        log.info("Inside global Exception handler - handling Resource Exists Exception");
        Map<String,Object> response = new HashMap<>();
        response.put("message","Resource Exists");
        response.put("error",ex.getMessage());

        return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String,Object>> handleGenericException(Exception ex){
        log.info("Inside global Exception handler - handling Generic Exceptions");
        Map<String,Object> response = new HashMap<>();
        response.put("message","Something went wrong Contact the admin");
        response.put("error",ex.getMessage());

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }
}
