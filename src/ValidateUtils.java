import java.util.Scanner;
import java.util.regex.Pattern;

public class ValidateUtils {
    public static final String PHONE_REGEX = "^0\\d{9}$"; // Số ĐT 10 số, bắt đầu bằng 0
    public static final String EMAIL_REGEX = "^[A-Za-z0-9+_.-]+@(.+)$";
    private static Scanner scanner = new Scanner(System.in);

    public static String inputWithRegex(String prompt, String regex, String errorMsg) {
        String input;
        while (true) {
            System.out.print(prompt);
            input = scanner.nextLine().trim();
            if (Pattern.matches(regex, input)) {
                return input;
            }
            System.err.println(errorMsg);
        }
    }

    public static String inputString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    // Hàm nhập xác nhận Y/N
    public static boolean confirm(String message) {
        System.out.print(message + " (Y/N): ");
        String confirm = scanner.nextLine().trim().toUpperCase();
        return confirm.equals("Y");
    }
}