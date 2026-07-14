package com.example.attendance.service;

import java.util.List;

import com.example.attendance.entity.Attendance;


public interface AttendanceService {


    Attendance saveAttendance(Attendance attendance);


    List<Attendance> getAllAttendance();


    Attendance getAttendanceById(Long id);


    Attendance updateAttendance(Long id, Attendance attendance);


    void deleteAttendance(Long id);

}