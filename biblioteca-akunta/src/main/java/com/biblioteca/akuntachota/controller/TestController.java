package com.biblioteca.akuntachota.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class TestController {

    @GetMapping("/test")
    public String testLogin() {
        System.out.println("=== TEST CONTROLLER EJECUTADO ===");
        return "login";
    }
    
    @GetMapping("/test-hello")
    @ResponseBody
    public String testHello() {
        return "<h1>¡Hola Mundo! La aplicación funciona - " + System.currentTimeMillis() + "</h1>";
    }
    
    @GetMapping("/test-dashboard")
    public String testDashboard() {
        return "dashboard";
    }
    
    @GetMapping("/test-simple")
    @ResponseBody
    public String testSimple() {
        return "SIMPLE TEST OK";
    }
    
    @GetMapping("/test-admin")
    public String testAdmin() {
        return "admin/dashboard";
    }
    
    @GetMapping("/test-bibliotecario")
    public String testBibliotecario() {
        return "bibliotecario/dashboard";
    }
    
    @GetMapping("/test-usuario")
    public String testUsuario() {
        return "usuario/dashboard";
    }
}