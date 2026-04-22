package com.example.employee.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Table(name = "position")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
// ลบ @JsonIdentityInfo ออก เพื่อให้ Employee แสดงผลเป็น Object เต็มรูปแบบ
public class Position {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long positionId;

    @Column(nullable = false)
    private String positionName;

    // หนึ่งตำแหน่ง มีพนักงานได้หลายคน
    @OneToMany(mappedBy = "position")
    @JsonIgnore // ใช้ตัวนี้แทนเพื่อตัดวงจรการวนลูป (Infinite Recursion)
    private List<Employee> employees;
}