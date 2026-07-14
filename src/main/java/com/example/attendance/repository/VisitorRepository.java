package com.example.attendance.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.attendance.entity.Visitor;

public interface VisitorRepository extends JpaRepository<Visitor, Long> {

}