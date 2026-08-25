package com.rickeipay.llm;

import java.math.BigDecimal;

public class TraceMetadata {
    private String department;
    private String environment;
    private String userId;
    private String sessionId;
    private String model;
    private BigDecimal estimatedCost;

    public TraceMetadata() {
    }

    public TraceMetadata(String department, String environment, String userId,
                         String sessionId, String model, BigDecimal estimatedCost) {
        this.department = department;
        this.environment = environment;
        this.userId = userId;
        this.sessionId = sessionId;
        this.model = model;
        this.estimatedCost = estimatedCost;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getEnvironment() {
        return environment;
    }

    public void setEnvironment(String environment) {
        this.environment = environment;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getSessionId() {
        return sessionId;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public BigDecimal getEstimatedCost() {
        return estimatedCost;
    }

    public void setEstimatedCost(BigDecimal estimatedCost) {
        this.estimatedCost = estimatedCost;
    }

    public java.util.Map<String, Object> toMap() {
        java.util.Map<String, Object> map = new java.util.HashMap<>();
        map.put("department", department);
        map.put("environment", environment);
        map.put("userId", userId);
        map.put("sessionId", sessionId);
        map.put("model", model);
        map.put("estimatedCost", estimatedCost);
        return map;
    }

    @Override
    public String toString() {
        return "TraceMetadata{"
                + "department='" + department + '\''
                + ", environment='" + environment + '\''
                + ", userId='" + userId + '\''
                + ", sessionId='" + sessionId + '\''
                + ", model='" + model + '\''
                + ", estimatedCost=" + estimatedCost
                + '}';
    }
}