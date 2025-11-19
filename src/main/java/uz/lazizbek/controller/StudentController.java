package uz.lazizbek.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import uz.lazizbek.dto.StudentDTO;
import uz.lazizbek.service.StudentService;

import java.util.List;

@RequestMapping(value = "/student")
@RestController
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping(value = {"/", ""})
    public ResponseEntity<List<StudentDTO>> getAll() {
        return ResponseEntity.ok(studentService.getAllStudents());
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<?> getById(@PathVariable("id") String id) {
        return ResponseEntity.ok(studentService.getById(id));
    }

    @PostMapping(value = "")
    public ResponseEntity<?> create(@Valid @RequestBody StudentDTO dto) {
        StudentDTO responseDTO = studentService.create(dto);
        ResponseEntity<StudentDTO> responseEntity = new ResponseEntity<>(responseDTO, HttpStatusCode.valueOf(200));
        return responseEntity;
    }

    @PutMapping(value = "/{id}")
    public ResponseEntity<?> update(@PathVariable("id") String id, @Valid @RequestBody StudentDTO dto) {
        boolean result = studentService.update(id, dto);
        ResponseEntity<Boolean> responseEntity = new ResponseEntity<>(result, HttpStatus.OK);
        return responseEntity;
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<?> delete(@PathVariable("id") String id) {
        boolean result = studentService.delete(id);
        return ResponseEntity.ok().body(result);
    }

}