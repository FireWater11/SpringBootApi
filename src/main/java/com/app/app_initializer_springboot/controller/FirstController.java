package com.app.app_initializer_springboot.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.app_initializer_springboot.domain.FirstDomain;
import com.app.app_initializer_springboot.service.FirstService;

// essa anotação indica que a classe "FirstController" vai receber requisições REST. Ele também aclopa em um só as anotações
// "Controller" e "ResponseBody"

@RestController
@RequestMapping("/user")

// essa anotação mapeia qual request eu quero usar, e sempre se deve passar um parametro
// Basicamente a minha classe "FirstController" vai escutar TUDO que vier do endpoint "/teste"

public class FirstController {

    @SuppressWarnings("FieldMayBeFinal")
    // @Autowired, indica que é auto injetavel, nao entendi como funciona, entao usar o outro jeito, apesar desse ser menos trabalhoso
    private FirstService responseFirstService;

    //o primeiro valor precisa ser o nome da classe que vc ta chamando, o segundo valor é o que vc vai usar dentro do metodo
    public FirstController(FirstService responseFirstService) {
        this.responseFirstService = responseFirstService;
    }   

    // eu ainda preciso informar para o Spring qual metodo ele vai usar (Post, Get, Patch etc)
    // aqui está usando o metodo GET, mas é so mudar o inicio que ele muda o metodo
    @GetMapping
    // @GetMapping("/get") ele ouviria para a rota "/teste/get"
    public String messageUser() {

        // estou chamando o metodo "messageUser" e passando um parametro 
        return responseFirstService.messageUser("Luidi");
    }

    @PostMapping("/new")
    // aqui eu to falando que o metodo vai usar algo que vier do body (RequestBody)
    public String messageUserPost(@RequestBody FirstDomain body) {
        return responseFirstService.messageUser(body.getName());
    }

    @PostMapping("/new/{id}")
    // (PathVariable) eu vou pegar o que vier na url da requisição e armazenar na variavel ID
    public String messageUserPostWithId(@PathVariable String id, @RequestBody FirstDomain body) {
        return responseFirstService.messageUser(body.getName());
    }
}
