package org.example.domain;

import org.example.domain.snapshot.DadosCliente;
import org.example.domain.snapshot.ItemComprado;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Document(collection = "venda")
public class Venda {

    @Id
    private String id;

    private BigDecimal value;

    private DadosCliente cliente;

    private List<ItemComprado> itens;

    public Venda() {
        itens = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public BigDecimal getValue() {
        return value;
    }

    public void setValue(BigDecimal value) {
        this.value = value;
    }

    public DadosCliente getCliente() {
        return cliente;
    }

    public void setCliente(DadosCliente cliente) {
        this.cliente = cliente;
    }

    public List<ItemComprado> getItemsComprados() {
        return itens;
    }

    public void setItemsComprados(ItemComprado itens) {
        this.itens.add(itens);
    }

    @Override
    public String toString() {
        return "Venda{" +
                "id='" + id + '\'' +
                ", value=" + value +
                ", cliente=" + cliente +
                ", itens=" + itens +
                '}';
    }
}
