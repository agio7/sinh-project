import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class TestBCrypt {
    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        String rawPassword = "123456";
        String hashedFromDB = "$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy";
        
        System.out.println("Testing BCrypt password verification:");
        System.out.println("Raw password: " + rawPassword);
        System.out.println("Hash from DB: " + hashedFromDB);
        System.out.println("Matches: " + encoder.matches(rawPassword, hashedFromDB));
        
        // Tạo hash mới
        String newHash = encoder.encode(rawPassword);
        System.out.println("\nNew hash generated: " + newHash);
        System.out.println("New hash matches: " + encoder.matches(rawPassword, newHash));
    }
}
