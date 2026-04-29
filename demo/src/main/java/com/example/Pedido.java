package com.example;

import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private String status;
    private List<Observer> observadores = new ArrayList<>();

    public void adicionarObservador(Observer o) {
        observadores.add(o);
    }

    public void removerObservador(Observer o) {
        observadores.remove(o);
    }

    // O método principal: muda o status e avisa a galera
    public void setStatus(String novoStatus) {
        this.status = novoStatus;
        notificarObservadores();
    }

    private void notificarObservadores() {
        for (Observer o : observadores) {
            o.update("O status do seu pedido mudou para: " + this.status);
        }
    }

    public String getStatus() { return status; }
}