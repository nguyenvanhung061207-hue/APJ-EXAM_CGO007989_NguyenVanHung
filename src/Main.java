import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ContactManager manager = new ContactManager();
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- CHƯƠNG TRÌNH QUẢN LÝ DANH BẠ ---");
            System.out.println("1. Xem danh sách");
            System.out.println("2. Thêm mới");
            System.out.println("3. Cập nhật");
            System.out.println("4. Xóa");
            System.out.println("5. Tìm kiếm");
            System.out.println("6. Đọc từ file");
            System.out.println("7. Ghi vào file");
            System.out.println("8. Thoát");
            System.out.print("Chọn chức năng: ");

            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                choice = -1;
            }

            switch (choice) {
                case 1: manager.displayAll(); break;
                case 2: manager.add(); break;
                case 3: manager.update(); break;
                case 4: manager.delete(); break;
                case 5: manager.search(); break;
                case 6: manager.readFromFile(); break;
                case 7: manager.writeToFile(); break;
                case 8: System.out.println("Thoát chương trình."); break;
                default: System.out.println("Chức năng không hợp lệ!");
            }
        } while (choice != 8);
    }
}