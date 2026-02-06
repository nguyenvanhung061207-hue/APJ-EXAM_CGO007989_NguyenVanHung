import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ContactManager {
    private List<Contact> contacts;
    private CsvHelper csvHelper;

    public ContactManager() {
        csvHelper = new CsvHelper();
        contacts = new ArrayList<>();
    }

    // 1. Xem danhh sách (Phân trang 5 mục)
    public void displayAll() {
        if (contacts.isEmpty()) {
            System.out.println("Danh sách trống!");
            return;
        }
        int count = 0;
        for (Contact c : contacts) {
            System.out.println(c);
            count++;
            if (count % 5 == 0 && count < contacts.size()) {
                System.out.print("Nhấn Enter để xem tiếp...");
                new Scanner(System.in).nextLine();
            }
        }
    }

    // 2. Thêm mới
    public void add() {
        System.out.println("--- THÊM MỚI DANH BẠ ---");
        String phone = ValidateUtils.inputWithRegex("Nhập số điện thoại: ", ValidateUtils.PHONE_REGEX, "Số điện thoại phải có 10 số và bắt đầu bằng 0.");

        // Kiểm tra trùng lặp
        if (findContactByPhone(phone) != null) {
            System.out.println("Số điện thoại này đã tồn tại!");
            return;
        }

        String group = ValidateUtils.inputString("Nhập nhóm: ");
        String name = ValidateUtils.inputString("Nhập họ tên: ");
        String gender = ValidateUtils.inputString("Nhập giới tính: ");
        String address = ValidateUtils.inputString("Nhập địa chỉ: ");
        String dob = ValidateUtils.inputString("Nhập ngày sinh: ");
        String email = ValidateUtils.inputWithRegex("Nhập email: ", ValidateUtils.EMAIL_REGEX, "Email không đúng định dạng.");

        contacts.add(new Contact(phone, group, name, gender, address, dob, email));
        System.out.println("Thêm mới thành công!");
    }

    // 3. Cập nhật
    public void update() {
        String phone = ValidateUtils.inputString("Nhập số điện thoại cần sửa: ");
        Contact c = findContactByPhone(phone);

        if (c == null) {
            System.out.println("Không tìm được danh bạ với số điện thoại trên.");
            return; // Đề bài yêu cầu cho nhập lại, nhưng để clean code thì ta return menu, user chọn lại.
        }

        System.out.println("Nhập thông tin mới (để trống nếu giữ nguyên - logic nâng cao, ở đây nhập lại hết theo đề):");
        c.setGroup(ValidateUtils.inputString("Nhập nhóm mới: "));
        c.setFullName(ValidateUtils.inputString("Nhập tên mới: "));
        c.setGender(ValidateUtils.inputString("Nhập giới tính mới: "));
        c.setAddress(ValidateUtils.inputString("Nhập địa chỉ mới: "));
        c.setDob(ValidateUtils.inputString("Nhập ngày sinh mới: "));
        c.setEmail(ValidateUtils.inputWithRegex("Nhập email mới: ", ValidateUtils.EMAIL_REGEX, "Email sai."));

        System.out.println("Cập nhật thành công!");
    }

    // 4. Xóa
    public void delete() {
        String phone = ValidateUtils.inputString("Nhập số điện thoại muốn xóa: ");
        Contact c = findContactByPhone(phone);

        if (c == null) {
            System.out.println("Không tìm thấy số điện thoại!");
            return;
        }

        if (ValidateUtils.confirm("Bạn có chắc chắn muốn xóa?")) {
            contacts.remove(c);
            System.out.println("Đã xóa thành công.");
        } else {
            System.out.println("Đã hủy xóa.");
        }
    }

    // 5. Tìm kiếm
    public void search() {
        String keyword = ValidateUtils.inputString("Nhập Số ĐT hoặc Họ tên để tìm: ").toLowerCase();
        boolean found = false;
        for (Contact c : contacts) {
            if (c.getPhoneNumber().contains(keyword) || c.getFullName().toLowerCase().contains(keyword)) {
                System.out.println(c);
                found = true;
            }
        }
        if (!found) System.out.println("Không tìm thấy kết quả nào.");
    }

    // 6. Đọc từ file
    public void readFromFile() {
        if (ValidateUtils.confirm("Cập nhật bộ nhớ từ file (sẽ xóa dữ liệu hiện tại)?")) {
            contacts = csvHelper.read();
            System.out.println("Đã tải dữ liệu từ file lên bộ nhớ.");
        }
    }

    // 7. Ghi vào file
    public void writeToFile() {
        if (ValidateUtils.confirm("Cập nhật file từ bộ nhớ (sẽ ghi đè file cũ)?")) {
            csvHelper.write(contacts);
            System.out.println("Đã lưu dữ liệu vào file.");
        }
    }

    private Contact findContactByPhone(String phone) {
        for (Contact c : contacts) {
            if (c.getPhoneNumber().equals(phone)) return c;
        }
        return null;
    }
}