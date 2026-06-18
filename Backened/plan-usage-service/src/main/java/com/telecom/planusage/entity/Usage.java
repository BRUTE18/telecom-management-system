package com.telecom.planusage.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "usage_details")
public class Usage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;
    private String dataUsed;
    private String smsUsed;
    private String voiceMinutes;
    private String remainingData;
    private String remainingSms;
    private String remainingTalktime;

    public Usage() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public String getDataUsed() { return dataUsed; }
    public void setDataUsed(String dataUsed) { this.dataUsed = dataUsed; }

    public String getSmsUsed() { return smsUsed; }
    public void setSmsUsed(String smsUsed) { this.smsUsed = smsUsed; }

    public String getVoiceMinutes() { return voiceMinutes; }
    public void setVoiceMinutes(String voiceMinutes) { this.voiceMinutes = voiceMinutes; }

    public String getRemainingData() { return remainingData; }
    public void setRemainingData(String remainingData) { this.remainingData = remainingData; }

    public String getRemainingSms() { return remainingSms; }
    public void setRemainingSms(String remainingSms) { this.remainingSms = remainingSms; }

    public String getRemainingTalktime() { return remainingTalktime; }
    public void setRemainingTalktime(String remainingTalktime) { this.remainingTalktime = remainingTalktime; }
}