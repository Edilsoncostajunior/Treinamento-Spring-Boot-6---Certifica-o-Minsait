package com.minsait.java.springdata.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.io.Serializable;

@Entity
@Table(name="products")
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
}
