package com.example.poc.jsf.boot.controller;

import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import org.springframework.stereotype.Component;

import java.io.Serializable;

@Named
@ViewScoped
@Component
public class DashboardController implements Serializable {

    private String nome = "Hello JSF!";

    public void salvar() {
        System.out.println("Olá, " + nome);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    @PostConstruct
    public void logStartup(){
        System.out.println("=============== starting up the controller ================");
    }
}
