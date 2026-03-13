package com.minsait.java.springdata.entity;

import javax.persistence.*;
import java.io.Serializable;
import java.util.List;

@Entity
@Table(name="orders")
public class Order  implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    private Long order_id;

    @Column(name = "order_date", length = 10, nullable = false)
    private String order_date;

    //@OneToOne(fetch = FetchType.EAGER)
    @OneToOne(fetch = FetchType.EAGER,cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "customer_id")
    private Customer customer;

    @OneToMany(fetch = FetchType.EAGER,cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinTable(name = "orders_products",
            joinColumns = @JoinColumn(name = "order_id"),
            inverseJoinColumns = @JoinColumn(name = "product_id"))
    private List<Product> products;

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

        return order_id != null && order_id.equals(((Order) obj).order_id);
    }

    @Override
    public String toString() {
        return "Order{" + "order_id=" + order_id
                + ", order_date=" + order_date
                    + ", customer=" + customer
                        + ", products=" + products + '}';
    }
}
