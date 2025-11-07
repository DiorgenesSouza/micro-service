package io.github.icompras.pedidos.controller.mappers;

import io.github.icompras.pedidos.controller.dto.ItemPedidoDTO;
import io.github.icompras.pedidos.model.ItemPedido;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ItemPedidoMapper {
    ItemPedido map(ItemPedidoDTO dto);
}
