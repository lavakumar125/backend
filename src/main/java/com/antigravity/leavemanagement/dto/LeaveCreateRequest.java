package com.antigravity.leavemanagement.dto;

import java.time.LocalDate;

public class LeaveCreateRequest {
    private Long userId;
    private String type;
    private LocalDate startDate;
    private LocalDate endDate;
    private String reason;

    public LeaveCreateRequest() {}

    public LeaveCreateRequest(Long userId, String type, LocalDate startDate, LocalDate endDate, String reason) {
        this.userId = userId;
        this.type = type;
        this.startDate = startDate;
        this.endDate = endDate;
        this.reason = reason;
    }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
}
