import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        AttendanceManager manager = new AttendanceManager();

        int choice;

        do {
            System.out.println("\n************** MENU QUẢN LÝ ĐIỂM DANH **************");
            System.out.println("1. Thêm sinh viên");
            System.out.println("2. Sửa sinh viên");
            System.out.println("3. Xóa sinh viên");
            System.out.println("4. Hiển thị danh sách sinh viên");
            System.out.println("5. Thoát");

            System.out.print("Lựa chọn của bạn: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    System.out.print("Nhập id sinh viên: ");
                    String id = sc.nextLine();

                    System.out.print("Nhập tên sinh viên: ");
                    String name = sc.nextLine();

                    manager.add(new Student(id, name));
                    break;

                case 2:
                    System.out.print("Nhập id sinh viên cần sửa: ");
                    String updateId = sc.nextLine();

                    int updateIndex = manager.findById(updateId);

                    if (updateIndex != -1) {
                        System.out.print("Nhập id mới: ");
                        String newId = sc.nextLine();

                        System.out.print("Nhập tên mới: ");
                        String newName = sc.nextLine();

                        manager.update(updateIndex,
                                new Student(newId, newName));
                    } else {
                        System.out.println("Không tìm thấy sinh viên.");
                    }
                    break;

                case 3:
                    System.out.print("Nhập id sinh viên cần xóa: ");
                    String deleteId = sc.nextLine();

                    int deleteIndex = manager.findById(deleteId);

                    if (deleteIndex != -1) {
                        manager.delete(deleteIndex);
                    } else {
                        System.out.println("Không tìm thấy sinh viên.");
                    }
                    break;

                case 4:
                    manager.display();
                    break;

                case 5:
                    System.out.println("Thoát chương trình.");
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ.");
            }

        } while (choice != 5);

        sc.close();
    }
}