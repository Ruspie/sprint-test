package com.example.sprint_test.controller;

import com.example.sprint_test.dto.UserDto;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class UserController {

    @GetMapping("/user")
    public String showUserForm(@ModelAttribute("userDto") UserDto userDto) {
        return "user/user-form";
    }

    @PostMapping("/user")
    public String checkUser(@Valid @ModelAttribute("userDto") UserDto userDto, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "user/user-form";
        }

        return "user/success";
    }

    @ExceptionHandler(NullPointerException.class)
    public ModelAndView handleEmployeeNotFoundException(HttpServletRequest request, Exception ex) {
        // Создаем объект ModelAndView и указываем имя JSP-страницы ("error")
        ModelAndView modelAndView = new ModelAndView();

        // Передаем объект исключения и URL запроса в модель для отображения на JSP
        modelAndView.addObject("exception", ex);
        modelAndView.addObject("url", request.getRequestURL());
        modelAndView.addObject("errorMessage", ex.getMessage());

        // Задаем имя представления (error.jsp)
        modelAndView.setViewName("errors/error");

        return modelAndView;
    }


}
