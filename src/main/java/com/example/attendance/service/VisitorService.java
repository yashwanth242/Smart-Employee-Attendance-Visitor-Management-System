package com.example.attendance.service;

import java.util.List;
import com.example.attendance.entity.Visitor;

public interface VisitorService {

    Visitor saveVisitor(Visitor visitor);

    List<Visitor> getAllVisitors();

    Visitor getVisitorById(Long id);

    Visitor updateVisitor(Long id, Visitor visitor);

    void deleteVisitor(Long id);
}