package com.wellsfargo.counselor.entity;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

@Entity
public class Appointment {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Temporal(TemporalType.TIMESTAMP)
    @Column(nullable = false)
    private Date appointmentDateTime;
    
    @Column(nullable = false)
    private String purpose;
    
    @Column(length = 500)
    private String notes;
    
    @Column(nullable = false)
    private String status; // SCHEDULED, COMPLETED, CANCELLED
    
    @ManyToOne
    @JoinColumn(name = "client_id", nullable = false)
    private Client client;
    
    public Appointment(Date appointmentDateTime, String purpose, String status, Client client) {
        this.appointmentDateTime = appointmentDateTime;
        this.purpose = purpose;
        this.status = status;
        this.client = client;
    }
    
    protected Appointment() {}
    
    // Getters
    public Long getId() { return id; }
    public Date getAppointmentDateTime() { return appointmentDateTime; }
    public String getPurpose() { return purpose; }
    public String getNotes() { return notes; }
    public String getStatus() { return status; }
    public Client getClient() { return client; }
    
    // Setters
    public void setAppointmentDateTime(Date appointmentDateTime) { this.appointmentDateTime = appointmentDateTime; }
    public void setPurpose(String purpose) { this.purpose = purpose; }
    public void setNotes(String notes) { this.notes = notes; }
    public void setStatus(String status) { this.status = status; }
    public void setClient(Client client) { this.client = client; }
}