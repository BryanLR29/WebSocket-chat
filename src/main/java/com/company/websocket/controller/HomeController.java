package com.company.websocket.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Clase controlsdora para manejar solicitudes
 */
@Controller
public class HomeController {

    /**
     * Maneja solicitudes GET requests to the "/" endpoint.
     *
     * @return View name para la pagina del cliente.
     */
    @GetMapping("/")
    public String index() {
        return "client";
    }
}

