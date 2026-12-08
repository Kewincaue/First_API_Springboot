package br.com.unicidades.primeiraapi;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping  
public class NinjaController {

    @GetMapping("/boasvindas")
    public String boasvindas() {
        return "Minha API na rota /boasvindas está funcionando!";
    }

    @GetMapping("/login")
    public String login() {
        return "Minha API na rota /login está funcionando!";
    }

    @GetMapping("/logout")
    public String logout() {
        return "Minha API na rota /logout está funcionando!";
    }
}