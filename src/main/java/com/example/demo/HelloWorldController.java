package com.example.demo;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1")
public class HelloWorldController {

    @RequestMapping(method= RequestMethod.GET, path="/HelloWorld")
    public String helloWorld(){

        return "Hello World";
    }
    @GetMapping(path="/ciao")
    public String ciao(@RequestParam(value ="nome",required = true) String nome,@RequestParam(value ="citta",required = true) String citta){
        return "ciao " + nome +" " +"Com'e il tempo in  " + citta + " ?";
    }
}
