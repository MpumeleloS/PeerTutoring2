package za.ac.cput.util;
/* ReviewRepository.java
 * Repository interface for Review
 * Author: Ncebakazi Ndiza 231097379
 * Date: 22 March 2026
 */
import java.util.regex.Pattern;

public class Helper {

    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

    public static boolean isNullOrEmpty(String str) {
        return str == null || str.trim().isEmpty();
    }

    public static boolean isValidEmail(String email) {
        if (isNullOrEmpty(email)) return false;
        return EMAIL_PATTERN.matcher(email).matches();
    }

    // FIXED: Only capitalize first letter, preserve rest of string
    public static String capitalizeFirstLetter(String str) {
        if (isNullOrEmpty(str)) return str;
        if (str.length() == 1) return str.toUpperCase();
        return str.substring(0, 1).toUpperCase() + str.substring(1);
    }

    public static String generateId(String prefix) {
        return prefix + System.currentTimeMillis();
    }

    public static Long generateLongId() {
        return System.currentTimeMillis();
    }

    public static boolean isPositive(int number) {
        return number > 0;
    }

    public static boolean isValidId(Long id) {
        return id != null && id > 0;
    }
}