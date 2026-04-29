package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class PedidoObserverTest {

    @Test
    public void deveNotificarInteressadosQuandoStatusMudar() {
        Pedido pedido = new Pedido();
        Cliente cliente = new Cliente();
        Restaurante restaurante = new Restaurante();

        pedido.adicionarObservador(cliente);
        pedido.adicionarObservador(restaurante);

        pedido.setStatus("Preparando");
        assertEquals("O status do seu pedido mudou para: Preparando", cliente.getUltimaMensagem());

        pedido.setStatus("Saiu para Entrega");
        assertEquals("O status do seu pedido mudou para: Saiu para Entrega", cliente.getUltimaMensagem());
    }
}