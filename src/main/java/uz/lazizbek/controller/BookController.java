package uz.lazizbek.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import uz.lazizbek.dto.BookDTO;
import uz.lazizbek.service.BookService;

import java.util.List;

@RestController
@RequestMapping(value = "/book")
public class BookController {

    @Autowired
    private BookService bookService;


    @GetMapping(value = {"/", ""})
    public ResponseEntity<List<BookDTO>> getAll() {
        return ResponseEntity.ok(bookService.getAllStudents());
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<?> getById(@PathVariable("id") String id) {
        return ResponseEntity.ok(bookService.getById(id));
    }

    @PostMapping(value = "")
    public ResponseEntity<?> create(@Valid @RequestBody BookDTO dto) {
        BookDTO responseDTO = bookService.create(dto);
        ResponseEntity<BookDTO> responseEntity = new ResponseEntity<>(responseDTO, HttpStatusCode.valueOf(200));
        return responseEntity;
    }

    @PutMapping(value = "/{id}")
    public ResponseEntity<?> update(@PathVariable("id") String id, @Valid @RequestBody BookDTO dto) {
        boolean result = bookService.update(id, dto);
        ResponseEntity<Boolean> responseEntity = new ResponseEntity<>(result, HttpStatus.OK);
        return responseEntity;
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<?> delete(@PathVariable("id") String id) {
        boolean result = bookService.delete(id);
        return ResponseEntity.ok().body(result);
    }
}
