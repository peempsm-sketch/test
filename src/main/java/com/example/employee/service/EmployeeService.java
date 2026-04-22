package com.example.employee.service;

import com.example.employee.dto.EmployeeRequestDTO;
import com.example.employee.entity.Employee;
import com.example.employee.entity.Position;
import com.example.employee.repository.EmployeeRepository;
import com.example.employee.repository.PositionRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page; // เพิ่ม Import
import org.springframework.data.domain.PageRequest; // เพิ่ม Import
import org.springframework.data.domain.Pageable; // เพิ่ม Import
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private PositionRepository positionRepository;

    // แก้ไข: รับพารามิเตอร์ page และ size เพิ่ม และเปลี่ยน Return Type เป็น Page<Employee>


    // โจทย์ข้อ 2: เพิ่มพนักงานใหม่ (ใช้ Bean Validation แทน if check ได้ถ้าแก้ DTO แล้ว)
    public Employee saveEmployee(EmployeeRequestDTO dto) {
        Position pos = positionRepository.findById(dto.getPositionId())
                .orElseThrow(() -> new RuntimeException("Position not found"));

        Employee emp = new Employee();
        emp.setFullname(dto.getFullname());
        emp.setTel(dto.getTel());
        emp.setPosition(pos);
        emp.setIsDeleted(false);

        return employeeRepository.save(emp);
    }

    // โจทย์ข้อ 3: แก้ไขข้อมูลพนักงาน
    public Employee updateEmployee(Long id, EmployeeRequestDTO dto) {
        Employee emp = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        if (dto.getFullname() != null) emp.setFullname(dto.getFullname());
        if (dto.getTel() != null) emp.setTel(dto.getTel());

        if (dto.getPositionId() != null) {
            Position pos = positionRepository.findById(dto.getPositionId())
                    .orElseThrow(() -> new RuntimeException("Position not found"));
            emp.setPosition(pos);
        }

        return employeeRepository.save(emp);
    }

    // โจทย์ข้อ 4: Soft Delete
    public void softDelete(Long id) {
        Employee emp = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));
        emp.setIsDeleted(true);
        employeeRepository.save(emp);
    }

    // โจทย์ข้อ 4: Hard Delete
    public void hardDelete(Long id) {
        employeeRepository.deleteById(id);
    }

    public List<Employee> multiSearch(String name, String tel, String posName) {
        // เปลี่ยนจาก searchMulti เป็นชื่อเมธอดใหม่ที่คุณเพิ่งแก้ใน Repository
        return employeeRepository.findByIsDeletedFalseAndFullnameContainingIgnoreCaseAndTelContainingAndPositionPositionNameContainingIgnoreCase(
                name, tel, posName);
    }

    public Page<Employee> getEmployeeList(int page, int size) {
        // สร้าง Pageable พร้อมสั่งให้เรียงตาม ID จากน้อยไปมากเสมอ
        Pageable pageable = PageRequest.of(page, size, Sort.by("empId").ascending());
        return employeeRepository.findByIsDeletedFalse(pageable);
    }
    public List<Employee> getAllEmployees() {
        return employeeRepository.findByIsDeletedFalse();
    }
}