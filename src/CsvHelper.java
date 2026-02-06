import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class CsvHelper {
    private static final String PATH = "data/contacts.csv";

    public List<Contact> read() {
        List<Contact> list = new ArrayList<>();
        File file = new File(PATH);
        if (!file.exists()) return list;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line = br.readLine(); // Bỏ qua header
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");
                if (values.length == 7) {
                    list.add(new Contact(values[0], values[1], values[2], values[3], values[4], values[5], values[6]));
                }
            }
        } catch (IOException e) {
            System.err.println("Lỗi đọc file: " + e.getMessage());
        }
        return list;
    }

    public void write(List<Contact> list) {
        File dir = new File("data");
        if (!dir.exists()) dir.mkdir();

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(PATH))) {
            bw.write("Số điện thoại,Nhóm,Họ tên,Giới tính,Địa chỉ,Ngày sinh,Email");
            bw.newLine();
            for (Contact c : list) {
                bw.write(c.toCSV());
                bw.newLine();
            }
        } catch (IOException e) {
            System.err.println("Lỗi ghi file: " + e.getMessage());
        }
    }
}