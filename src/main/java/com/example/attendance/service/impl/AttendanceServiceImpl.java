package com.example.attendance.service.impl;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.attendance.entity.Attendance;
import com.example.attendance.repository.AttendanceRepository;
import com.example.attendance.service.AttendanceService;


@Service
public class AttendanceServiceImpl implements AttendanceService{


    @Autowired
    private AttendanceRepository attendanceRepository;



    @Override
    public Attendance saveAttendance(Attendance attendance){

        return attendanceRepository.save(attendance);
    }



    @Override
    public List<Attendance> getAllAttendance(){

        return attendanceRepository.findAll();
    }



    @Override
    public Attendance getAttendanceById(Long id){

        return attendanceRepository.findById(id)
                .orElseThrow(() ->
                new RuntimeException("Attendance not found"));
    }



    @Override
    public Attendance updateAttendance(Long id, Attendance attendance){

        Attendance existing =
                attendanceRepository.findById(id)
                .orElseThrow(() ->
                new RuntimeException("Attendance not found"));


        existing.setEmployeeId(attendance.getEmployeeId());
        existing.setDate(attendance.getDate());
        existing.setCheckIn(attendance.getCheckIn());
        existing.setCheckOut(attendance.getCheckOut());
        existing.setStatus(attendance.getStatus());


        return attendanceRepository.save(existing);
    }



    @Override
    public void deleteAttendance(Long id){

        attendanceRepository.deleteById(id);
    }

}