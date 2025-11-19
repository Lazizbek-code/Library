package uz.lazizbek.service;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import uz.lazizbek.dto.BookDTO;

import java.util.LinkedList;
import java.util.List;
import java.util.UUID;

@Service
public class BookService {

    private List<BookDTO> bookList = new LinkedList<>();

    public BookService() {
        BookDTO dto1 = new BookDTO();
        dto1.setId(UUID.randomUUID().toString());
        dto1.setTitle("Shum bola");
        dto1.setAuthor("G'afur G'ulom");
        dto1.setPublishYear(1936);
        bookList.add(dto1);

        BookDTO dto2 = new BookDTO();
        dto2.setId(UUID.randomUUID().toString());
        dto2.setTitle("Oʻtkan kunlar");
        dto2.setAuthor("Abdulla Qodiriy");
        dto2.setPublishYear(1926);
        bookList.add(dto2);
    }

    public List<BookDTO> getAllStudents(){
        return bookList;
    }

    public BookDTO getById(@PathVariable("id") String id){
        BookDTO exist = get(id);
        if (exist == null){
            throw new IllegalArgumentException("Book not found");
        }
        return exist;
    }

    public BookDTO create(@RequestBody BookDTO dto){
        dto.setId(UUID.randomUUID().toString());
        bookList.add(dto);
        return dto;
    }

    public boolean update(@PathVariable("id") String id, @RequestBody BookDTO dto){
        BookDTO exist = get(id);
        if (exist == null){
            throw new IllegalArgumentException("Book not found");
        }
        exist.setTitle(dto.getTitle());
        exist.setAuthor(dto.getAuthor());
        exist.setPublishYear(dto.getPublishYear());
        return true;
    }

    public boolean delete(@PathVariable("id") String id){
        BookDTO exist = get(id);
        if (exist == null){
            throw new IllegalArgumentException("Book not found");
        }
        bookList.remove(exist);
        return true;
    }


    public BookDTO get(String id){
        for (BookDTO exist : bookList){
            if (exist.getId().equals(id)){
                return exist;
            }
        }
        return null;
    }
}
