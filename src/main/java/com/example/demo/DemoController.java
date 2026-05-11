package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {

    @GetMapping("/")
    public String index(){
        return "<!DOCTYPE html>\n" + //
                        "<html xmlns:th=\"http://thymeleaf.org\">\n" + //
                        "<head>\n" + //
                        "    <title>Maven Button</title>\n" + //
                        "</head>\n" + //
                        "<body>\n" + //
                        "    <h2>Spring Boot Maven Action</h2>\n" + //
                        "    <!-- This button calls a mapping in the controller -->\n" + //
                        "    <form action=\"#\" th:action=\"@{/run-maven}\" method=\"post\">\n" + //
                        "        <button type=\"submit\">Run Maven Goal</button>\n" + //
                        "    </form>\n" + //
                        "</body>\n" + //
                        "</html>\n" + //
                        "";
    }

        @GetMapping("/hello")
    public String index_two(){
        return "Hello";
    }
    
}
