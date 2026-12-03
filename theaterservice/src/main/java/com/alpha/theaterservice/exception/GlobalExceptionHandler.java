package com.alpha.theaterservice.exception;
import java.util.HashMap;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.alpha.theaterservice.dto.ResponseStructure;

import jakarta.validation.ConstraintViolationException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(TheaterAlreadyExistWithContactException.class)
    public ResponseEntity<ResponseStructure<String>> handleTheaterAlreadyExist(
            TheaterAlreadyExistWithContactException ex) {
        ResponseStructure<String> response = new ResponseStructure<>();
        response.setStatuscode(HttpStatus.CONFLICT.value());
        response.setMessage(ex.getMessage());
        response.setData(null);

        return new ResponseEntity<>(response, HttpStatus.CONFLICT);
    }
    
    @ExceptionHandler(TheaterNotFoundException.class)
    public ResponseEntity<ResponseStructure<String>> handleTheaterNotFound(
            TheaterNotFoundException ex) {
        ResponseStructure<String> response = new ResponseStructure<>();
        response.setStatuscode(HttpStatus.NOT_FOUND.value());
        response.setMessage(ex.getMessage());
        response.setData(null);
        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }
    
    @ExceptionHandler(MovieNotFoundException.class)
    public ResponseEntity<ResponseStructure<String>> handleMovieNotFound(
            MovieNotFoundException ex) {

        ResponseStructure<String> response = new ResponseStructure<>();

        response.setStatuscode(HttpStatus.NOT_FOUND.value());
        response.setMessage(ex.getMessage());
        response.setData(null);

        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }
    
    @ExceptionHandler(InvalidScreenNumberException.class)
    public ResponseEntity<ResponseStructure<String>> handleInvalidScreen(
            InvalidScreenNumberException ex) {

        ResponseStructure<String> response = new ResponseStructure<>();

        response.setStatuscode(HttpStatus.BAD_REQUEST.value());
        response.setMessage(ex.getMessage());
        response.setData(null);

        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(ShowAlreadyExistsException.class)
    public ResponseEntity<ResponseStructure<String>> handleShowExists(
            ShowAlreadyExistsException ex) {

        ResponseStructure<String> response = new ResponseStructure<>();

        response.setStatuscode(HttpStatus.CONFLICT.value());
        response.setMessage(ex.getMessage());
        response.setData(null);

        return new ResponseEntity<>(response, HttpStatus.CONFLICT);
    }
    
    @ExceptionHandler(ShowNotFoundException.class)
    public ResponseEntity<ResponseStructure<String>> handleShowNotFound(
            ShowNotFoundException ex) {

        ResponseStructure<String> response = new ResponseStructure<>();

        response.setStatuscode(HttpStatus.NOT_FOUND.value());
        response.setMessage(ex.getMessage());
        response.setData(null);

        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }
    
    @ExceptionHandler(SeatNotAvailableException.class)
    public ResponseEntity<ResponseStructure<String>> handleSeatNotAvailable(
            SeatNotAvailableException ex) {

        ResponseStructure<String> response = new ResponseStructure<>();

        response.setStatuscode(HttpStatus.CONFLICT.value());
        response.setMessage(ex.getMessage());
        response.setData(null);

        return new ResponseEntity<>(response, HttpStatus.CONFLICT);
    }
    
    @ExceptionHandler(SeatNotFoundException.class)
    public ResponseEntity<ResponseStructure<String>> handleSeatNotFound(
            SeatNotFoundException ex) {

        ResponseStructure<String> response = new ResponseStructure<>();

        response.setStatuscode(HttpStatus.NOT_FOUND.value());
        response.setMessage(ex.getMessage());
        response.setData(null);

        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }
    
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseStructure<HashMap<String,String>> handleMethodArgumentNotValidException(
    		MethodArgumentNotValidException ex){
    	ResponseStructure<HashMap<String, String>> responseStructure=new ResponseStructure<HashMap<String,String>>();
    	responseStructure.setStatuscode(HttpStatus.BAD_REQUEST.value());
    	responseStructure.setMessage("Data Validation failed,Error Count:"+ex.getErrorCount());
    	HashMap<String ,String> map=new HashMap<String, String>();
    	List<ObjectError> objectErrors=ex.getAllErrors();
    	for(ObjectError objectError:objectErrors) {
    		FieldError fieldError=(FieldError) objectError;
    		map.put(fieldError.getField(), objectError.getDefaultMessage());
    	}
    	responseStructure.setData(map);
    	return responseStructure;
   }
    
    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ResponseStructure<String>> handleConstraintViolation(
            ConstraintViolationException ex) {

        ResponseStructure<String> response = new ResponseStructure<>();

        response.setStatuscode(400);
        response.setMessage("Data Validation Failed");
        response.setData(ex.getMessage());

        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }
}
