package com.antigravity.leavemanagement.controller;

import com.antigravity.leavemanagement.entity.LeaveRequest;
import com.antigravity.leavemanagement.entity.User;
import com.antigravity.leavemanagement.dto.*;
import com.antigravity.leavemanagement.service.LeaveRequestService;
import com.antigravity.leavemanagement.repository.LeaveRequestRepository;
import com.antigravity.leavemanagement.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.time.LocalDate;

@RestController
@RequestMapping("/api/leaves")
public class LeaveRequestController {

    @Autowired
    private LeaveRequestService leaveService;

    @GetMapping("/all")
    public List<LeaveRequestDTO> getAllRequests() {
        return leaveService.getAllRequests();
    }

    @GetMapping("/user/{userId}")
    public List<LeaveRequestDTO> getUserRequests(@PathVariable Long userId) {
        return leaveService.getRequestsByUserId(userId);
    }

    @PostMapping("/create")
    public ResponseEntity<LeaveRequestDTO> createRequest(@RequestBody LeaveCreateRequest request) {
        return ResponseEntity.ok(leaveService.createRequest(request));
    }

    @PutMapping("/update-status/{id}")
    public ResponseEntity<LeaveRequestDTO> updateStatus(@PathVariable Long id, @RequestBody Map<String, String> payload) {
        String newStatus = payload.get("status");
        return ResponseEntity.ok(leaveService.updateStatus(id, newStatus));
    }
}
