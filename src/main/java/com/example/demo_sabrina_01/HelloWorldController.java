package com.example.demo_sabrina_01;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v2")
public class HelloWorldController {
    @RequestMapping(method = RequestMethod.GET, path = "/helloWorld")
    public String helloWorld(){
        return "Hello World!";
    }

    @GetMapping(path = "/ciao/{provincia}")
    public Saluto ciao(@PathVariable String provincia ,
                       @RequestParam(required = true) String nome){
        String saluto =  "Ciao" + " " + nome + " " + "," + "com'è il tempo in " + "?";
        return new Saluto(nome, provincia, saluto);
    }
}

