package com.example.attendance.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.attendance.entity.LeaveRequest;
import com.example.attendance.repository.LeaveRepository;
import com.example.attendance.service.LeaveService;

@Service
public class LeaveServiceImpl implements LeaveService {

    @Autowired
    private LeaveRepository leaveRepository;

    @Override
    public LeaveRequest saveLeave(LeaveRequest leaveRequest) {

        // Every new leave request starts as PENDING
        leaveRequest.setStatus("PENDING");

        return leaveRepository.save(leaveRequest);
    }

    @Override
    public List<LeaveRequest> getAllLeaves() {
        return leaveRepository.findAll();
    }

    @Override
    public LeaveRequest getLeaveById(Long id) {
        return leaveRepository.findById(id).orElse(null);
    }

    @Override
    public LeaveRequest updateLeave(Long id, LeaveRequest leaveRequest) {

        LeaveRequest existing = leaveRepository.findById(id).orElse(null);

        if (existing != null) {
            existing.setEmployeeId(leaveRequest.getEmployeeId());
            existing.setLeaveType(leaveRequest.getLeaveType());
            existing.setStartDate(leaveRequest.getStartDate());
            existing.setEndDate(leaveRequest.getEndDate());
            existing.setReason(leaveRequest.getReason());
            existing.setStatus(leaveRequest.getStatus());

            return leaveRepository.save(existing);
        }

        return null;
    }

    @Override
    public void deleteLeave(Long id) {
        leaveRepository.deleteById(id);
    }

    @Override
    public LeaveRequest approveLeave(Long id) {

        LeaveRequest leave = leaveRepository.findById(id).orElse(null);

        if (leave != null) {
            leave.setStatus("APPROVED");
            return leaveRepository.save(leave);
        }

        return null;
    }

    @Override
    public LeaveRequest rejectLeave(Long id) {

        LeaveRequest leave = leaveRepository.findById(id).orElse(null);

        if (leave != null) {
            leave.setStatus("REJECTED");
            return leaveRepository.save(leave);
        }

        return null;
    }
}