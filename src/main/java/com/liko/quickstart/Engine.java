package com.liko.quickstart;

import org.springframework.stereotype.Controller;

@Controller
public class Engine {
    public String start() {
        return "Engine started";
    }
}
