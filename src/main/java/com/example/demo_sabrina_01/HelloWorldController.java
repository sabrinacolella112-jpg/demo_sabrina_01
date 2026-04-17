package com.example.demo_sabrina_01;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1")
public class HelloWorldController {
    @RequestMapping(method = RequestMethod.GET, path = "/helloWorld")
    public String helloWorld(){
        return "Hello World!";
    }

    @GetMapping(path = "/ciao")
    public String ciao(@RequestParam(required = true) String nome, @RequestParam String provincia){
        return "Ciao" + " " + nome + " " + "," + "com'è il tempo in " + provincia + "?";
    }
}

