package com.example.attendance.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.attendance.entity.Visitor;
import com.example.attendance.service.VisitorService;


@RestController
@RequestMapping("/visitors")
@CrossOrigin("*")
public class VisitorController {


    @Autowired
    private VisitorService visitorService;


    @PostMapping
    public Visitor addVisitor(@RequestBody Visitor visitor) {
        return visitorService.saveVisitor(visitor);
    }


    @GetMapping
    public List<Visitor> getAllVisitors() {
        return visitorService.getAllVisitors();
    }


    @GetMapping("/{id}")
    public Visitor getVisitor(@PathVariable Long id) {
        return visitorService.getVisitorById(id);
    }


    @DeleteMapping("/{id}")
    public String deleteVisitor(@PathVariable Long id) {
        visitorService.deleteVisitor(id);
        return "Visitor deleted successfully";
    }
}