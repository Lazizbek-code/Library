package uz.lazizbek.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BookDTO {
    private String id;

    @NotBlank(message = "Title required")
    @Size(min = 2, max = 255, message = "Title length must be between 2 and 255")
    private String title;

    @NotBlank(message = "Author required")
    @Size(min = 2, max = 50, message = "Author length must be between 2 and 50")
    private String author;

    @NotNull(message = "publishYear required")
    private Integer publishYear;
}
