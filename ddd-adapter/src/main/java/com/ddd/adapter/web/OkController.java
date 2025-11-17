package com.ddd.adapter.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/ok")

public class OkController {

    @GetMapping("test")
    public String isOk() {
        return "ok";
    }
}
