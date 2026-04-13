package com.restaurant.exception;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.multipart.MaxUploadSizeExceededException;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MaxUploadSizeExceededException.class)
    public String handleMaxSize(Model model) {
        model.addAttribute("error", "File vượt quá dung lượng 10MB!");
        return "combo-add";
    }

    @ExceptionHandler(Exception.class)
    public String handleAll(Model model) {
        model.addAttribute("error", "Lỗi hệ thống!");
        return "error";
    }
}