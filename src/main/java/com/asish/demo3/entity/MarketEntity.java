package com.asish.demo3.entity;

import jakarta.persistence.*;


@Entity
@Table(name="myMarket")
public class MarketEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public long id;
    @Column(nullable = false)
    public String equity;

    @Column
    public long price;

    public MarketEntity(long id ,String equity,long price){
        this.id=id;
        this.equity=equity;
        this.price=price;

    }

    public String getEquity() {
        return equity;
    }

    public void setEquity(String equity) {
        this.equity = equity;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getPrice() {
        return price;
    }

    public void setPrice(long price) {
        this.price = price;
    }
}
