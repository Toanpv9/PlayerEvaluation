package com.example.Player_Information.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class PlayerDTO {
    private Integer id;

    @NotBlank(message = "Tên là bắt buộc")
    private String name;

    private String fullName;

    @Min(value = 1)
    private Integer age;

    @NotNull(message = "Vui lòng chọn chỉ số")
    private Integer indexId;

    @NotNull(message = "Giá trị không được trống")
    private Float value;
}