package com.example.demo;

import java.util.NoSuchElementException;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.ModelAndView;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@ControllerAdvice

public class GlobalExceptionHandler {

    @ExceptionHandler(NoSuchElementException.class)
    public ModelAndView handleNotFound(NoSuchElementException ex, HttpServletRequest request){
        log.warn("Data tidak ditemukan: {} {}", request.getMethod(), request.getRequestURI());

        return buildErrorPage(
            HttpStatus.NOT_FOUND,
            "Data tidak ditemukan",
            "Data yang Anda cari tidak ada atau sudah di hapus.");
        
    }

    private ModelAndView buildErrorPage(HttpStatus status, String title, String message){
        ModelAndView mav = new ModelAndView("error-page");
        mav.setStatus(status);
        mav.addObject("status", status.value());
        mav.addObject("title", title);
        mav.addObject("message", message);
        return mav;
    }



}
