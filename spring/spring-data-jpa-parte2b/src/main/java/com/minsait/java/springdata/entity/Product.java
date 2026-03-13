package com.minsait.java.springdata.entity;

import javax.persistence.*;
import java.io.Serializable;

@Entity
@Table(name="products")
@NamedStoredProcedureQuery(name = "Product.procedure_sp_atualiza", procedureName = "sp_atualiza", parameters = {
        @StoredProcedureParameter(mode = ParameterMode.IN, name = "id", type = Integer.class),
        @StoredProcedureParameter(mode = ParameterMode.INOUT, name = "preco", type = Float.class) })

public class Product  implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    private Long product_id;

    @Column(name = "product_name", length = 255, nullable = false)
    private String product_name;

    @Column(name = "price", precision = 10, scale = 2)
    private Float price;

    public Long getProduct_id() {
        return product_id;
    }

    @Override
    public int hashCode() {
        return 2021;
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

        return product_name != null && product_name.equals(((Product) obj).product_name);
    }

    @Override
    public String toString() {
        return "Product{" + "product_id=" + product_id
                + ", product_name=" + product_name
                    + ", price=" + price + '}';
    }
}
