import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] arrStudent = new String[0];

        do {
            System.out.println("\n********************** MENU **********************");
            System.out.println("1. Thêm tên sinh viên");
            System.out.println("2. Hiển thị danh sách sinh viên");
            System.out.println("3. Tìm tên sinh viên chứa từ khóa");
            System.out.println("4. Đếm số sinh viên có tên bắt đầu bằng chữ cái nhập vào");
            System.out.println("5. Sắp xếp danh sách tên theo thứ tự A-Z");
            System.out.println("6. Thoát");
            System.out.print("Nhập vào lựa chọn của bạn: ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    System.out.print("Nhập tên sinh viên mới: ");
                    String newStudent = sc.nextLine();

                    // Tạo mảng mới lớn hơn 1 phần tử
                    String[] newArr = new String[arrStudent.length + 1];

                    // Copy dữ liệu cũ
                    for (int i = 0; i < arrStudent.length; i++) {
                        newArr[i] = arrStudent[i];
                    }

                    // Thêm sinh viên mới
                    newArr[arrStudent.length] = newStudent;

                    // Gán lại mảng
                    arrStudent = newArr;

                    System.out.println("Thêm sinh viên thành công!");
                    break;

                case 2:
                    if (arrStudent.length == 0) {
                        System.out.println("Danh sách sinh viên đang trống!");
                    } else {
                        System.out.println("Danh sách sinh viên:");
                        for (int i = 0; i < arrStudent.length; i++) {
                            System.out.println((i + 1) + ". " + arrStudent[i]);
                        }
                    }
                    break;

                case 3:
                    System.out.print("Nhập từ khóa cần tìm: ");
                    String keyword = sc.nextLine();

                    boolean found = false;

                    for (String student : arrStudent) {
                        if (student.toLowerCase().contains(keyword.toLowerCase())) {
                            System.out.println(student);
                            found = true;
                        }
                    }

                    if (!found) {
                        System.out.println("Không tìm thấy sinh viên phù hợp!");
                    }
                    break;

                case 4:
                    System.out.print("Nhập chữ cái cần đếm: ");
                    char letter = sc.nextLine().toLowerCase().charAt(0);

                    int count = 0;

                    for (String student : arrStudent) {
                        if (student.toLowerCase().charAt(0) == letter) {
                            count++;
                        }
                    }

                    System.out.println("Có " + count + " sinh viên bắt đầu bằng chữ '" + letter + "'");
                    break;

                case 5:
                    Arrays.sort(arrStudent);

                    System.out.println("Danh sách sau khi sắp xếp:");

                    for (String student : arrStudent) {
                        System.out.println(student);
                    }
                    break;

                case 6:
                    System.out.println("Chương trình kết thúc!");
                    System.exit(0);

                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }

        } while (true);
    }
}