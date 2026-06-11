package com.wellsfargo.counselor.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

@Entity
public class Holding {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String symbol;
    
    @Column(nullable = false)
    private String securityName;
    
    @Column(nullable = false)
    private Integer quantity;
    
    @Column(nullable = false)
    private Double purchasePrice;
    
    @Column(nullable = false)
    private Double currentPrice;
    
    @ManyToOne
    @JoinColumn(name = "portfolio_id", nullable = false)
    private Portfolio portfolio;
    
    public Holding(String symbol, String securityName, Integer quantity, 
                   Double purchasePrice, Double currentPrice, Portfolio portfolio) {
        this.symbol = symbol;
        this.securityName = securityName;
        this.quantity = quantity;
        this.purchasePrice = purchasePrice;
        this.currentPrice = currentPrice;
        this.portfolio = portfolio;
    }
    
    protected Holding() {}
    
    // Getters
    public Long getId() { return id; }
    public String getSymbol() { return symbol; }
    public String getSecurityName() { return securityName; }
    public Integer getQuantity() { return quantity; }
    public Double getPurchasePrice() { return purchasePrice; }
    public Double getCurrentPrice() { return currentPrice; }
    public Portfolio getPortfolio() { return portfolio; }
    
    // Setters
    public void setSymbol(String symbol) { this.symbol = symbol; }
    public void setSecurityName(String securityName) { this.securityName = securityName; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
    public void setPurchasePrice(Double purchasePrice) { this.purchasePrice = purchasePrice; }
    public void setCurrentPrice(Double currentPrice) { this.currentPrice = currentPrice; }
    public void setPortfolio(Portfolio portfolio) { this.portfolio = portfolio; }
    
    // Business method to calculate gain/loss
    public Double getGainLoss() {
        return (currentPrice - purchasePrice) * quantity;
    }
}