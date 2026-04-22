package com.example.employee.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class EmployeeRequestDTO {

    @NotBlank(message = "FullName is required") // ตรวจสอบห้ามเป็นค่าว่าง หรือมีแต่ช่องว่าง
    private String fullname;

    // ดักให้เป็นตัวเลข 0-9 เท่านั้น และต้องมีความยาวครบ 10 หลักพอดี
    @Pattern(regexp = "^[0-9]{10}$", message = "Telephone number must be 10 digits")
    private String tel;

    @NotNull(message = "Position ID is required") // ตรวจสอบห้ามเป็น null (ต้องส่งตัวเลขมา)
    private Long positionId;
}