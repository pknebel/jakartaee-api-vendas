package com.knebel.estudos.jakarta.resource.dto;

import java.math.BigDecimal;
import java.util.Set;

public class PedidoVendaDTO extends AbstractDTO{

    private Long id;
    private ClienteDTO cliente;
    private UsuarioDTO usuario;
    private BigDecimal valorTotal;
    private Set<ItemPedidoVendaDTO> itens;

    @Override
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public ClienteDTO getCliente() {
        return cliente;
    }

    public void setCliente(ClienteDTO cliente) {
        this.cliente = cliente;
    }

    public UsuarioDTO getUsuario() {
        return usuario;
    }

    public void setUsuario(UsuarioDTO usuario) {
        this.usuario = usuario;
    }

    public BigDecimal getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(BigDecimal valorTotal) {
        this.valorTotal = valorTotal;
    }

    public Set<ItemPedidoVendaDTO> getItens() {
        return itens;
    }

    public void setItens(Set<ItemPedidoVendaDTO> itens) {
        this.itens = itens;
    }
}
