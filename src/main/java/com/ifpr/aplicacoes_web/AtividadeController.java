package com.ifpr.aplicacoes_web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import jakarta.servlet.http.HttpServletRequest;

@RestController
public class AtividadeController {

    @GetMapping("/")
    public String olaMundo() {
        return "Olá mundo"; 
    }

    //Controladora com o endereço /requisicao
    @GetMapping("/requisicao") 
    public String dadosRequisicao(HttpServletRequest request) {
        return "Método: " + request.getMethod() + "<br>" + 
               "URI do Pedido: " + request.getRequestURI() + "<br>" + 
               "Protocolo: " + request.getProtocol();
    }

    //Controladora com o endereço /cabecalhos
    @GetMapping("/cabecalhos")
    public String dadosCabecalho(
            @RequestHeader("host") String host,
            @RequestHeader("user-agent") String userAgent, 
            @RequestHeader("accept-encoding") String acceptEncoding, 
            @RequestHeader("accept-language") String acceptLanguage) { 
        
        return "Host: " + host + "<br>" +
               "User-Agent: " + userAgent + "<br>" +
               "Accept-Encoding: " + acceptEncoding + "<br>" +
               "Accept-Language: " + acceptLanguage;
    }

    //Controladora com o endereço /saudacao
    @GetMapping("/saudacao")
    public String saudacaoPersonalizada(@RequestParam String nome) { 
        return "Olá, " + nome + "!";
    }
}