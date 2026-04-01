package com.antigravity.leavemanagement.service;

import com.antigravity.leavemanagement.dto.LeaveCreateRequest;
import com.antigravity.leavemanagement.dto.LeaveRequestDTO;

import java.util.List;

public interface LeaveRequestService {
    List<LeaveRequestDTO> getAllRequests();
    List<LeaveRequestDTO> getRequestsByUserId(Long userId);
    LeaveRequestDTO createRequest(LeaveCreateRequest request);
    LeaveRequestDTO updateStatus(Long id, String status);
}
