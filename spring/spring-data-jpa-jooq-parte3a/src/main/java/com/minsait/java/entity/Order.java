package com.minsait.java.entity;

import javax.persistence.*;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Order  implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    private Long order_id;

    @Column(name = "order_date", length = 10, nullable = false)
    private String order_date;

    @OneToOne(fetch = FetchType.EAGER,cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "customer_id")
    private Customer customer;

    public Long getOrder_id() {
        return order_id;
    }

    public void setOrder_id(Long order_id) {
        this.order_id = order_id;
    }

    public String getOrder_date() {
        return order_date;
    }

    public void setOrder_date(String order_date) {
        this.order_date = order_date;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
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

        return order_id != null && order_id.equals(((Order) obj).order_id);
    }

    @Override
    public String toString() {
        return "Order{" + "order_id=" + order_id
                + ", order_date=" + order_date + ", customer=" + customer + '}';
    }
}
