package com.example.aulaum.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.aulaum.models.somaDTO;

@RestController
public class ExemploController {
    @GetMapping("/Ola")
    public String OlaMundo(
        @RequestParam(value = "nome" ) String nome,
    @RequestParam(value = "sobrenome") String sobrenome) {
    return "Olá" + nome + "" + sobrenome;
     
    }      
    // forma de obter a url por meio de ID
    @GetMapping("/obter-por-id/{id}")
    public String obterPorId(
        // colocando como "int" ele só aceita até 10 carateres de id, mas se colocar como "long" ele aceitará mais
        @PathVariable(value = "id") int id){
            return "ID: " + id;
        }
    
    //lembrar de colocar na atividade de fixação que o professor passou, que precisa criar um em "models" uma calsse para os produtos
    // forma de obter url por meio do corpo dop codigo
    @PostMapping("/somar")
    public Integer somar (@RequestBody somaDTO dado) {
        return dado.getNum1() + dado.getNum2();
    }
}

    


