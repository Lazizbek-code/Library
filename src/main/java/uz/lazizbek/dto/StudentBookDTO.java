package uz.lazizbek.dto;

import lombok.Getter;
import lombok.Setter;
import uz.lazizbek.Enum.BookStatus;

import java.time.LocalDate;

@Getter
@Setter
public class StudentBookDTO {
    private String id;
    private String studentId;
    private String bookId;
    private LocalDate createdDate;
    private BookStatus status;
    private LocalDate returnedDate;

    private StudentDTO student;
    private BookDTO book;
}
