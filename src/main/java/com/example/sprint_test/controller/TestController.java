package com.example.sprint_test.controller;

import com.example.sprint_test.dto.TestDto;
import com.example.sprint_test.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Controller
@RequiredArgsConstructor
public class TestController {

    private final UserService userService;
    private final Logger logger =  LoggerFactory.getLogger(TestController.class);

    @GetMapping("/test/create")
    public ResponseEntity createJson() {
        try {
            String testDtoString = userService.generateTestDto();

            return new ResponseEntity<>(testDtoString, HttpStatus.OK);
        } catch (Exception ex) {
            logger.error("1 showForm", ex);
            return new  ResponseEntity<>(ex.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping("/test/valid")
    public ResponseEntity testValid(@Valid @RequestBody TestDto testDto) {

       // if (bindingResult.hasErrors())
         //   return new ResponseEntity<>(bindingResult.getFieldErrors(), HttpStatus.BAD_REQUEST);

        try {
            logger.info("testDto = {}", testDto);
            return new ResponseEntity<>("OK", HttpStatus.OK);
        } catch (Exception ex) {
            logger.error("testValid", ex);
            return new  ResponseEntity<>(ex.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping("/test/customValid")
    public ResponseEntity testCustomValid(@RequestBody TestDto testDto) {
        try {
            userService.validateTestDto(testDto);
            logger.info("testDto = {}", testDto);
            return new ResponseEntity<>("OK", HttpStatus.OK);
        } catch (Exception ex) {
            logger.error("testCustomValid", ex);
            return new  ResponseEntity<>(ex.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

}
