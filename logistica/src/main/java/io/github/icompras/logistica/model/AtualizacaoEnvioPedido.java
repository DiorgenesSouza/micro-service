package io.github.icompras.logistica.model;

public record AtualizacaoEnvioPedido (
        Long codigo, StatusPedido status, String codigoRastreio){
}
