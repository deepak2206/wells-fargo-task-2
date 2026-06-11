package com.wellsfargo.counselor.entity;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

@Entity
public class Portfolio {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String portfolioName;
    
    @Column(nullable = false)
    private Double totalValue;
    
    @Temporal(TemporalType.TIMESTAMP)
    private Date lastUpdated;
    
    @OneToOne
    @JoinColumn(name = "client_id", unique = true, nullable = false)
    private Client client;
    
    @OneToMany(mappedBy = "portfolio", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Holding> holdings = new ArrayList<>();
    
    public Portfolio(String portfolioName, Double totalValue, Client client) {
        this.portfolioName = portfolioName;
        this.totalValue = totalValue;
        this.client = client;
        this.lastUpdated = new Date();
    }
    
    protected Portfolio() {}
    
    // Getters
    public Long getId() { return id; }
    public String getPortfolioName() { return portfolioName; }
    public Double getTotalValue() { return totalValue; }
    public Date getLastUpdated() { return lastUpdated; }
    public Client getClient() { return client; }
    public List<Holding> getHoldings() { return holdings; }
    
    // Setters
    public void setPortfolioName(String portfolioName) { this.portfolioName = portfolioName; }
    public void setTotalValue(Double totalValue) { this.totalValue = totalValue; }
    public void setLastUpdated(Date lastUpdated) { this.lastUpdated = lastUpdated; }
    public void setClient(Client client) { this.client = client; }
    public void setHoldings(List<Holding> holdings) { this.holdings = holdings; }
}