package com.example.employee.repository;

import com.example.employee.entity.Employee;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    // 1. เส้น Search แบบเพื่อน: ใช้ชื่อเมธอดที่ระบุเงื่อนไขยาวๆ แทน @Query
    // ชื่อเมธอดนี้จะทำการค้นหาพนักงานที่: ยังไม่ลบ + ชื่อตรง + เบอร์ตรง + ชื่อตำแหน่งตรง
    List<Employee> findByIsDeletedFalseAndFullnameContainingIgnoreCaseAndTelContainingAndPositionPositionNameContainingIgnoreCase(
            String fullname,
            String tel,
            String positionName);

    // 2. สำหรับดึงพนักงานทั้งหมดแบบแบ่งหน้า (Pagination)
    Page<Employee> findByIsDeletedFalse(Pageable pageable);

    // เพิ่มตัวนี้ต่อจาก findByIsDeletedFalse(Pageable pageable) เดิมครับ
    List<Employee> findByIsDeletedFalse();
}