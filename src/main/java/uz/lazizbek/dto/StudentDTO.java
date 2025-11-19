package uz.lazizbek.dto;


import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class StudentDTO {

    private String id;

    @NotBlank(message = "Name required")
    @Size(min = 2, max = 255, message = "Name length must be between 2 and 255")
    private String name;

    @NotBlank(message = "Surname required")
    @Size(min = 2, max = 255, message = "Name length must be between 2 and 255")
    private String surname;

    @NotBlank(message = "phone required")
    @Size(min = 12, max = 12, message = "Enter current phone number")
    private String phone;

    private LocalDate createdDate;


}
