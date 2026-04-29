package com.example;

public class Restaurante implements Observer {
    @Override
    public void update(String mensagem) {
        System.out.println("[PAINEL COZINHA] Log de sistema: " + mensagem);
    }
}