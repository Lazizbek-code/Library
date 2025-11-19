package uz.lazizbek.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import uz.lazizbek.dto.BookDTO;
import uz.lazizbek.dto.StudentBookDTO;
import uz.lazizbek.service.StudentBookService;

import java.util.List;

@RequestMapping(value = "/student_book")
@RestController
public class StudentBookController {

    @Autowired
    private StudentBookService studentBookService;

    @PostMapping("")
    public ResponseEntity<?> create(@Valid @RequestBody StudentBookDTO dto) {
        StudentBookDTO responseDTO = studentBookService.create(dto);
        return ResponseEntity.ok().body(responseDTO);
    }

    @PutMapping("")
    public ResponseEntity<?> update(@Valid @RequestBody StudentBookDTO dto) {
        StudentBookDTO responseDTO = studentBookService.returnedBook(dto);
        return ResponseEntity.ok().body(responseDTO);
    }

    @GetMapping(value = "")
    public ResponseEntity<List<StudentBookDTO>> get() {
        return ResponseEntity.ok(studentBookService.studentBookList());
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<StudentBookDTO> show(@PathVariable("id") String id) {
        return ResponseEntity.ok(studentBookService.studentBookById(id));
    }

    @GetMapping(value = "/student/{id}")
    public ResponseEntity<List<StudentBookDTO>> student(@PathVariable("id") String id) {
        return ResponseEntity.ok(studentBookService.allByStudentId(id));
    }

    @GetMapping(value = "/book/{id}")
    public ResponseEntity<List<StudentBookDTO>> book(@PathVariable("id") String id) {
        return ResponseEntity.ok(studentBookService.allByBookId(id));
    }
}
