package uz.lazizbek.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import uz.lazizbek.Enum.BookStatus;
import uz.lazizbek.dto.BookDTO;
import uz.lazizbek.dto.StudentBookDTO;
import uz.lazizbek.dto.StudentDTO;

import java.time.LocalDate;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;

@Service
public class StudentBookService {

    @Autowired
    private StudentService studentService;

    @Autowired
    private BookService bookService;

    private List<StudentBookDTO> studentBookList = new LinkedList<>();

    public StudentBookDTO create(StudentBookDTO dto) {

        StudentDTO student = studentService.getById(dto.getStudentId());
        if (student == null) {
            throw new IllegalArgumentException("Student not found");
        }

        BookDTO book = bookService.getById(dto.getBookId());
        if (book == null) {
            throw new IllegalArgumentException("Book not found");
        }

        StudentBookDTO studentBook = new StudentBookDTO();
        studentBook.setId(UUID.randomUUID().toString());
        studentBook.setStudentId(dto.getStudentId());
        studentBook.setBookId(dto.getBookId());
        studentBook.setStatus(BookStatus.TAKEN);
        studentBook.setCreatedDate(LocalDate.now());
        studentBook.setStudent(student);
        studentBook.setBook(book);
        studentBookList.add(studentBook);
        return studentBook;
    }

    public StudentBookDTO returnedBook(StudentBookDTO dto) {
        for (StudentBookDTO studentBook : studentBookList) {
            if (studentBook.getStudentId().equals(dto.getStudentId())
                    && studentBook.getBookId().equals(dto.getBookId())
                    && studentBook.getStatus().equals(BookStatus.TAKEN)
            ) {
                studentBook.setStatus(BookStatus.RETURNED);
                studentBook.setReturnedDate(LocalDate.now());
                StudentDTO student = studentService.get(studentBook.getStudentId());
                studentBook.setStudent(student);
                BookDTO book = bookService.get(studentBook.getBookId());
                studentBook.setBook(book);
                return studentBook;
            }
        }
        throw new IllegalArgumentException("Student Book not found");
    }

    public List<StudentBookDTO> studentBookList() {
        return studentBookList;
    }

    public StudentBookDTO studentBookById(String id){
        StudentBookDTO studentBook = get(id);
        if (studentBook == null){
            throw new IllegalArgumentException("StudentBook not found");
        }
        StudentDTO student = studentService.get(studentBook.getStudentId());
        studentBook.setStudent(student);
        BookDTO book = bookService.get(studentBook.getBookId());
        studentBook.setBook(book);
        return studentBook;
    }

    public StudentBookDTO get(String id){
        for (StudentBookDTO exist : studentBookList){
            if (exist.getId().equals(id)){
                return exist;
            }
        }
        return null;
    }


    public List<StudentBookDTO> allByStudentId(String id) {
        List<StudentBookDTO> dtoList = new LinkedList<>();
        for (StudentBookDTO studentBook : studentBookList){
            if (studentBook.getStudentId().equals(id)){
                StudentDTO student = studentService.get(studentBook.getStudentId());
                studentBook.setStudent(student);
                BookDTO book = bookService.get(studentBook.getBookId());
                studentBook.setBook(book);
                dtoList.add(studentBook);
            }
        }

        return dtoList;
    }

    public List<StudentBookDTO> allByBookId(String id) {
        List<StudentBookDTO> dtoList = new LinkedList<>();
        for (StudentBookDTO studentBook : studentBookList){
            if (studentBook.getBookId().equals(id)){
                StudentDTO student = studentService.get(studentBook.getStudentId());
                studentBook.setStudent(student);
                BookDTO book = bookService.get(studentBook.getBookId());
                studentBook.setBook(book);
                dtoList.add(studentBook);
            }
        }

        return dtoList;
    }
}
