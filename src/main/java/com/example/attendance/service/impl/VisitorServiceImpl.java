package com.example.attendance.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.attendance.entity.Visitor;
import com.example.attendance.repository.VisitorRepository;
import com.example.attendance.service.VisitorService;


@Service
public class VisitorServiceImpl implements VisitorService {

    @Autowired
    private VisitorRepository visitorRepository;


    @Override
    public Visitor saveVisitor(Visitor visitor) {
        return visitorRepository.save(visitor);
    }


    @Override
    public List<Visitor> getAllVisitors() {
        return visitorRepository.findAll();
    }


    @Override
    public Visitor getVisitorById(Long id) {

        return visitorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Visitor not found"));
    }


    
    @Override
    public Visitor updateVisitor(Long id, Visitor visitor) {

        Visitor existingVisitor = visitorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Visitor not found"));


        existingVisitor.setPhone(visitor.getPhone());
        existingVisitor.setPurpose(visitor.getPurpose());


        return visitorRepository.save(existingVisitor);
    }


    @Override
    public void deleteVisitor(Long id) {

        visitorRepository.deleteById(id);

    }
}