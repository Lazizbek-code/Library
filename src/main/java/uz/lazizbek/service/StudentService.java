package uz.lazizbek.service;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import uz.lazizbek.dto.StudentDTO;

import java.time.LocalDate;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;

@Service
public class StudentService {

    private List<StudentDTO> studentList = new LinkedList<>();

    public StudentService() {
        StudentDTO dto1 = new StudentDTO();
        dto1.setId(UUID.randomUUID().toString());
        dto1.setName("Ali");
        dto1.setSurname("Aliyev");
        dto1.setPhone("998911400999");
        dto1.setCreatedDate(LocalDate.now());
        studentList.add(dto1);

        StudentDTO dto2 = new StudentDTO();
        dto2.setId(UUID.randomUUID().toString());
        dto2.setName("Vali");
        dto2.setSurname("Valiyev");
        dto2.setPhone("998911400888");
        dto2.setCreatedDate(LocalDate.now());
        studentList.add(dto2);
    }

    public List<StudentDTO> getAllStudents(){
        return studentList;
    }

    public StudentDTO getById(@PathVariable("id") String id){
        StudentDTO exist = get(id);
        if (exist == null){
            throw new IllegalArgumentException("Student not found");
        }
        return exist;
    }

    public StudentDTO create(@RequestBody StudentDTO dto){
        dto.setId(UUID.randomUUID().toString());
        studentList.add(dto);
        return dto;
    }

    public boolean update(@PathVariable("id") String id, @RequestBody StudentDTO dto){
        StudentDTO exist = get(id);
        if (exist == null){
            throw new IllegalArgumentException("Student not found");
        }
        exist.setName(dto.getName());
        exist.setSurname(dto.getSurname());
        exist.setPhone(dto.getPhone());
        return true;
    }

    public boolean delete(@PathVariable("id") String id){
        StudentDTO exist = get(id);
        if (exist == null){
            throw new IllegalArgumentException("Student not found");
        }
        studentList.remove(exist);
        return true;
    }

    public StudentDTO get(String id){
        for (StudentDTO exist : studentList){
            if (exist.getId().equals(id)){
                return exist;
            }
        }
        return null;
    }
}
