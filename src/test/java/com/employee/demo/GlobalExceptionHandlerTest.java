package com.employee.demo;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.context.request.ServletWebRequest;
import org.springframework.web.context.request.WebRequest;

import com.employee.demo.dto.EmployeeRequestDto;

import static org.junit.jupiter.api.Assertions.*;

public class GlobalExceptionHandlerTest {

    GlobalExceptionHandler handler = new GlobalExceptionHandler();

    WebRequest request = new ServletWebRequest(new MockHttpServletRequest());

    @Test
    void testHandleNotFound() {
        ResourceNotFoundException ex = new ResourceNotFoundException("Not found");

        ResponseEntity<ErrorResponse> response =
                handler.handleNotFound(ex, request);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertEquals("Not found", response.getBody().getMessage());
    }

    @Test
    void testHandleAll() {
        Exception ex = new Exception("Boom!");

        ResponseEntity<ErrorResponse> response =
                handler.handleAll(ex, request);

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertEquals("Boom!", response.getBody().getMessage());
    }
    @Test
    void testHandleValidation() {
        MockHttpServletRequest reqObj = new MockHttpServletRequest();
        ServletWebRequest request = new ServletWebRequest(reqObj);

        EmployeeRequestDto dto = new EmployeeRequestDto();
        BeanPropertyBindingResult bindingResult =
                new BeanPropertyBindingResult(dto, "employee");

        bindingResult.rejectValue("name", "error.code", "Name is required");

        MethodArgumentNotValidException ex =
                new MethodArgumentNotValidException(null, bindingResult);

        ResponseEntity<ErrorResponse> response =
                handler.handleValidation(ex, request);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
    }



}
