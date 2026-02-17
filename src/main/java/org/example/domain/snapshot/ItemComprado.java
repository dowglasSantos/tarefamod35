package org.example.domain.snapshot;

import java.math.BigDecimal;

public class ItemComprado {
    private String idItem;

    private String nameItem;

    private String eanItem;

    private BigDecimal valor;

    public String getIdItem() {
        return idItem;
    }

    public void setIdItem(String idItem) {
        this.idItem = idItem;
    }

    public String getNameItem() {
        return nameItem;
    }

    public void setNameItem(String nameItem) {
        this.nameItem = nameItem;
    }

    public String getEanItem() {
        return eanItem;
    }

    public void setEanItem(String eanItem) {
        this.eanItem = eanItem;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }
}
