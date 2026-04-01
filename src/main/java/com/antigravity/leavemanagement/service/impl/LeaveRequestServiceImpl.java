package com.antigravity.leavemanagement.service.impl;

import com.antigravity.leavemanagement.dto.LeaveCreateRequest;
import com.antigravity.leavemanagement.dto.LeaveRequestDTO;
import com.antigravity.leavemanagement.entity.LeaveRequest;
import com.antigravity.leavemanagement.entity.User;
import com.antigravity.leavemanagement.repository.LeaveRequestRepository;
import com.antigravity.leavemanagement.repository.UserRepository;
import com.antigravity.leavemanagement.service.LeaveRequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class LeaveRequestServiceImpl implements LeaveRequestService {

    @Autowired
    private LeaveRequestRepository leaveRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public List<LeaveRequestDTO> getAllRequests() {
        return leaveRepository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<LeaveRequestDTO> getRequestsByUserId(Long userId) {
        return leaveRepository.findByUserId(userId).stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public LeaveRequestDTO createRequest(LeaveCreateRequest request) {
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        LeaveRequest leaveRequest = new LeaveRequest(
                user,
                request.getType(),
                request.getStartDate(),
                request.getEndDate(),
                request.getReason(),
                "Pending"
        );

        LeaveRequest savedRequest = leaveRepository.save(leaveRequest);
        return mapToDTO(savedRequest);
    }

    @Override
    public LeaveRequestDTO updateStatus(Long id, String status) {
        LeaveRequest leaveRequest = leaveRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Leave request not found"));

        leaveRequest.setStatus(status);
        LeaveRequest updatedRequest = leaveRepository.save(leaveRequest);
        return mapToDTO(updatedRequest);
    }

    private LeaveRequestDTO mapToDTO(LeaveRequest leaveRequest) {
        return new LeaveRequestDTO(
                leaveRequest.getId(),
                leaveRequest.getUser().getName(),
                leaveRequest.getType(),
                leaveRequest.getStartDate(),
                leaveRequest.getEndDate(),
                leaveRequest.getReason(),
                leaveRequest.getStatus()
        );
    }
}
