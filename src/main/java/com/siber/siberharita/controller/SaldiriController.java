package com.siber.siberharita.controller;

import com.siber.siberharita.model.Saldiri;
import com.siber.siberharita.service.SimulasyonServisi;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SaldiriController {
    @Autowired
    private SimulasyonServisi servis;

    @GetMapping("/api/saldiri-yap")
    public Saldiri saldiriGetir() {
        return servis.rastgeleSaldiriUret();
    }
}