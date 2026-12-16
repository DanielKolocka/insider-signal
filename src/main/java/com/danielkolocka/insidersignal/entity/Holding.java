package com.danielkolocka.insidersignal.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity                         // "Hibernate, manage this class"
@Table(name = "holding")
public class Holding {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 8)
    private String ticker;

    @Column(nullable = false, precision = 20, scale = 8)
    private BigDecimal shares;

    protected Holding() {}
    public Holding( String ticker, BigDecimal shares) {
        this.ticker = ticker;
        this.shares = shares;
    }

    public Long getId() {
        return id;
    }
    public String getTicker() {
        return ticker;
    }
    public BigDecimal getShares() {
        return shares;
    }
    public void setShares(BigDecimal shares) {
        this.shares = shares;
    }
}
