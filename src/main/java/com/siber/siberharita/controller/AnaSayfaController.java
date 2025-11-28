package com.siber.siberharita.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AnaSayfaController {
    @GetMapping("/")
    public String anaSayfa() {
        return "index"; // index.html dosyasını çağırır
    }
 // Giris kısmı burası
@GetMapping("/giris")
public String girisSayfasi() {
    return "login"; // login.html dosyasını açar

    }
}