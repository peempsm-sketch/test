package com.example.employee.controller;

import com.example.employee.entity.Position;
import com.example.employee.repository.PositionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/positions")
public class PositionController {

    @Autowired
    private PositionRepository positionRepository;

    // ดูรายการตำแหน่งงานทั้งหมด (Master Data)
    @GetMapping
    public List<Position> getAllPositions() {
        return positionRepository.findAll();
    }

    // เพิ่มตำแหน่งงานใหม่
    @PostMapping
    public Position createPosition(@RequestBody Position position) {
        return positionRepository.save(position);
    }
}