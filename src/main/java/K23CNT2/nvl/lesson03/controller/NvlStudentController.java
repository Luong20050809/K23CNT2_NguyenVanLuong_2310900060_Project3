package K23CNT2.nvl.lesson03.controller;

import K23CNT2.nvl.lesson03.entity.NvlStudent;
import K23CNT2.nvl.lesson03.service.NvlServiceStudent;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@RestController
public class NvlStudentController {
    @Autowired
    public NvlServiceStudent nvlServiceStudent;

    @GetMapping("/student-list")
    public List<NvlStudent> getAllStudents() {
        return  nvlServiceStudent.getNvlStudents();
    }

    @GetMapping("/student/{tvcId}")
    public NvlStudent getNvlStudentById(@PathVariable String nvlId)
    {
        Long param = Long.parseLong(nvlId);
        return  nvlServiceStudent.getNvlStudent(param);
    }

}
