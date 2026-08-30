package util;

import java.security.MessageDigest;

public class PasswordEncrypt {

    public static String hashPassword(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] bytes = md.digest(password.getBytes("UTF-8"));

            StringBuilder sb = new StringBuilder();
            for (byte b : bytes) {
                sb.append(String.format("%02x", b)); // convert to hex
            }
            return sb.toString();
        } catch (Exception e) {
            e.printStackTrace();
            return password; // fallback (not ideal, but avoids crash)
        }
    }
}
