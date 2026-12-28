package com.danielkolocka.insidersignal.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.PositiveOrZero;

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

    @PositiveOrZero
    @Column(nullable = false, precision = 20, scale = 8)
    private BigDecimal avg_cost;

    protected Holding() {}
    public Holding( String ticker, BigDecimal shares, BigDecimal avg_cost) {
        this.ticker = ticker;
        this.shares = shares;
        this.avg_cost = avg_cost;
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
    public BigDecimal getAvg_cost() {return avg_cost; }
    public void setShares(BigDecimal shares) {
        this.shares = shares;
    }
    public void setAvg_cost(BigDecimal avg_cost) {
        this.avg_cost = avg_cost;
    }
}
