package K23CNT2.nvl.lesson03.service;

import K23CNT2.nvl.lesson03.entity.NvlStudent;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service class: NvlServiceStudent
 * <p>Lớp dịch vụ thực hiện các chức năng thao tác với List
 Object Student</p>
 *
 * @author Nguyễn Văn Lượng
 * @version 1.0
 * @Date 10/11/2025
 */

@Service
public class NvlServiceStudent {
    List<NvlStudent> nvlStudents ;

    public  NvlServiceStudent(){
        nvlStudents = List.of(
                new NvlStudent(1L, "Nguyễn Văn Lượng", 20, true, "Hà Nội", "0964729904", "luonghanoi2005@gmail.com"),
                new NvlStudent(2L, "Trần Thị Bình", 21, false, "Hải Phòng", "0987654321", "binh.tran@example.com"),
                new NvlStudent(3L, "Lê Minh Cường", 22, true, "Đà Nẵng", "0905123456", "cuong.le@example.com"),
                new NvlStudent(4L, "Phạm Thảo Vy", 19, false, "TP. Hồ Chí Minh", "0978123456", "vy.pham@example.com"),
                new NvlStudent(5L, "Võ Đức Hoàng", 23, true, "Cần Thơ", "0932123456", "hoang.vo@example.com"),
                new NvlStudent(6L, "Hoàng Lan Chi", 20, false, "Nam Định", "0945123123", "chi.hoang@example.com"),
                new NvlStudent(7L, "Ngô Văn Tuấn", 24, true, "Thanh Hóa", "0915456789", "tuan.ngo@example.com"),
                new NvlStudent(8L, "Đặng Mai Hương", 22, false, "Nghệ An", "0967345678", "huong.dang@example.com"),
                new NvlStudent(9L, "Lý Quốc Bảo", 21, true, "Bình Dương", "0902345678", "bao.ly@example.com"),
                new NvlStudent(10L, "Đỗ Thị Hạnh", 20, false, "Vĩnh Long", "0923456789", "hanh.do@example.com")
        );
    }
    // Các phương thức
    // Lấy toàn bộ danh sách sinh viên
    public List<NvlStudent> getNvlStudents() {
        return  nvlStudents;
    }

    // Lấy sinh viên theo id
    public NvlStudent getNvlStudent(Long nvlId) {
        return nvlStudents.stream()
                .filter(student -> student
                        .getNvlId() == nvlId)
                .findFirst().orElse(null);
    }

}
