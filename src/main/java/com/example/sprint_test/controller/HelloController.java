package com.example.sprint_test.controller;

import com.example.sprint_test.model.User;
import jakarta.websocket.server.PathParam;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class HelloController {

    private final Logger logger = LoggerFactory.getLogger(HelloController.class);

    @PostMapping("/test/hello/{testParam}")
    public String getHello(Model model, @PathVariable() String testParam, @RequestBody User user) {

        logger.info("User {}", user);

        model.addAttribute("message", "Hello world from HelloController by url /hello, test param = " + testParam);

        return "hello";
    }

    @RequestMapping(path = "/test/hello-new", method = RequestMethod.GET)
    public String getNewHello(Model model) {
        model.addAttribute("message", "NEW Hello world from HelloController by url /test/hello-new");

        return "hello";
    }

}
