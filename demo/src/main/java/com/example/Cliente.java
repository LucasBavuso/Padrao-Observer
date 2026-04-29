package com.example;

public class Cliente implements Observer {
    private String ultimaMensagem;

    @Override
    public void update(String mensagem) {
        this.ultimaMensagem = mensagem;
        System.out.println("[CELULAR] " + mensagem);
    }

    public String getUltimaMensagem() { return ultimaMensagem; }
}

