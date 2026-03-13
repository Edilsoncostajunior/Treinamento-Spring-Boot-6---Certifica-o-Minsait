package com.minsait.java.springdata.entity;

import jakarta.persistence.*;
import java.io.Serializable;

@Entity
@Table(name="orders")
public class Order  implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    private Long order_id;

    @Column(name = "order_date", length = 10, nullable = false)
    private String order_date;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "customer")
    private Customer customer;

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
                + ", order_date=" + order_date + ", customer=" + customer + '}';
    }
}
