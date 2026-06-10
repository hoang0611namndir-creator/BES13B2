import java.util.ArrayList;

public class AttendanceManager implements Manage<Student> {

    private ArrayList<Student> students;

    public AttendanceManager() {
        students = new ArrayList<>();
    }

    @Override
    public void add(Student item) {
        students.add(item);
        System.out.println("Sinh viên đã được thêm thành công.");
    }

    @Override
    public void update(int index, Student item) {
        if (index >= 0 && index < students.size()) {
            students.set(index, item);
            System.out.println("Cập nhật sinh viên thành công.");
        } else {
            System.out.println("Không tìm thấy sinh viên.");
        }
    }

    @Override
    public void delete(int index) {
        if (index >= 0 && index < students.size()) {
            students.remove(index);
            System.out.println("Xóa sinh viên thành công.");
        } else {
            System.out.println("Không tìm thấy sinh viên.");
        }
    }

    @Override
    public void display() {
        if (students.isEmpty()) {
            System.out.println("Danh sách sinh viên trống.");
            return;
        }

        System.out.printf("%-10s %-30s\n", "ID", "Tên sinh viên");

        for (Student student : students) {
            System.out.println(student);
        }
    }

    // Tìm vị trí sinh viên theo ID
    public int findById(String id) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId().equals(id)) {
                return i;
            }
        }
        return -1;
    }
}