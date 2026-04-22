package com.example.employee.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "employee")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long empId;

    @Column(nullable = false)
    private String fullname;


    @Column(name = "tel", length = 10) // กำหนดให้ฐานข้อมูลสร้าง varchar(10)
    private String tel;

    @ManyToOne
    @JoinColumn(name = "position_id", nullable = false)
    // ลบ @JsonManagedReference และ @JsonIdentityReference ออก
    // เพื่อให้มันแสดงผลเป็น Object { "positionId": 1, "positionName": "..." }
    private Position position;

    @Column(nullable = false)
    private Boolean isDeleted = false;
}