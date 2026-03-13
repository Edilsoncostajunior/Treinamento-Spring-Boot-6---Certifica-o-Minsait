package com.minsait.java.springdata.entity;

import org.springframework.data.annotation.Id;

import java.util.Objects;

public class Customer {

    @Id
    private String id;

    private String descricao;

    private String quantidade;

    public Customer(String id, String descricao, String quantidade) {
        this.id = id;
        this.descricao = descricao;
        this.quantidade = quantidade;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, descricao,quantidade);
    }

    @Override
    public boolean equals(Object obj) {

        if (obj == null) {
            return false;
        }

        if (this == obj) {
            return true;
        }

        if (getClass() != obj.getClass()) {
            return false;
        }

        return Objects.equals(id, ((Customer) obj).id)
                && descricao != null && descricao.equals(((Customer) obj).descricao)
                    && quantidade != null && quantidade.equals(((Customer) obj).quantidade);
    }

    @Override
    public String toString() {
        return "Customer {" + "id=" + id
                + ", descricao=" + descricao + '}'
                    + ", quantidade=" + quantidade + '}';
    }
}
