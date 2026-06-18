package com.telecom.planusage.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "plans")
public class Plan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String planName;
    private String planType;
    private double price;
    private String validity;
    private String dataLimit;
    private String smsLimit;
    private String talktime;
    private String benefits;

    public Plan() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getPlanName() { return planName; }
    public void setPlanName(String planName) { this.planName = planName; }

    public String getPlanType() { return planType; }
    public void setPlanType(String planType) { this.planType = planType; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public String getValidity() { return validity; }
    public void setValidity(String validity) { this.validity = validity; }

    public String getDataLimit() { return dataLimit; }
    public void setDataLimit(String dataLimit) { this.dataLimit = dataLimit; }

    public String getSmsLimit() { return smsLimit; }
    public void setSmsLimit(String smsLimit) { this.smsLimit = smsLimit; }

    public String getTalktime() { return talktime; }
    public void setTalktime(String talktime) { this.talktime = talktime; }

    public String getBenefits() { return benefits; }
    public void setBenefits(String benefits) { this.benefits = benefits; }
}