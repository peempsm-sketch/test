package com.example.employee.controller;

import com.example.employee.dto.EmployeeRequestDTO; // นำเข้า DTO
import com.example.employee.entity.Employee;
import com.example.employee.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    // โจทย์ข้อ 1: ดูรายการพนักงานทั้งหมด + ค้นหาตามเงื่อนไข
    // โจทย์ข้อ 2: เพิ่มพนักงานใหม่ (แก้ไขให้รับ DTO)
    @PostMapping
    public Employee createEmployee(@Valid @RequestBody EmployeeRequestDTO employeeDto) {
        return employeeService.saveEmployee(employeeDto);
    }

    // โจทย์ข้อ 3: แก้ไขข้อมูลพนักงาน (แก้ไขให้รับ DTO)
    @PutMapping("/{id}")
    public Employee updateEmployee(@PathVariable Long id, @Valid @RequestBody EmployeeRequestDTO employeeDto) {
        return employeeService.updateEmployee(id, employeeDto);
    }

    // โจทย์ข้อ 4: Soft Delete
    @DeleteMapping("/{id}/soft")
    public String softDelete(@PathVariable Long id) {
        employeeService.softDelete(id);
        return "Soft delete successful for ID: " + id;
    }

    // โจทย์ข้อ 4: Hard Delete
    @DeleteMapping("/{id}/hard")
    public String hardDelete(@PathVariable Long id) {
        employeeService.hardDelete(id);
        return "Hard delete successful for ID: " + id;
    }

    @GetMapping("/search")
    public List<Employee> search(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String tel,
            @RequestParam(required = false) String posName) {
        return employeeService.multiSearch(name, tel, posName);
    }
    @GetMapping("/list") // เส้นทางใหม่: /api/employees/list
    public Page<Employee> getList(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return employeeService.getEmployeeList(page, size);
    }
    @GetMapping("/all") // เส้นทางใหม่คือ http://localhost:8081/api/employees/all
    public List<Employee> getAll() {
        return employeeService.getAllEmployees();
    }
}