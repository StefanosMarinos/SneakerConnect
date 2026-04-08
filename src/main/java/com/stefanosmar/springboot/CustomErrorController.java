package com.stefanosmar.springboot;

import org.springframework.boot.web.servlet.error.ErrorController;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class CustomErrorController implements ErrorController {

    @RequestMapping("/error")
    public String handleError() {
        // Οτιδήποτε άκυρο (π.χ. /katiakyro) θα σε στέλνει στο templates/error.html
        return "error";
    }
}