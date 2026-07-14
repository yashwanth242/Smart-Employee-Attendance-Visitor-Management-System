package com.example.attendance.service;

import java.util.List;

import com.example.attendance.entity.LeaveRequest;

public interface LeaveService {

    LeaveRequest saveLeave(LeaveRequest leaveRequest);

    List<LeaveRequest> getAllLeaves();

    LeaveRequest getLeaveById(Long id);

    LeaveRequest updateLeave(Long id, LeaveRequest leaveRequest);

    void deleteLeave(Long id);

    LeaveRequest approveLeave(Long id);

    LeaveRequest rejectLeave(Long id);
}