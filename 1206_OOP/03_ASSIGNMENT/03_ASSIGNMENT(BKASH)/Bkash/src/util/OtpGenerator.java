package util;

import java.util.Random;

public class OtpGenerator {
    public static String generateOtp(){
        Random random = new Random();
        int number = 100000 + random.nextInt(900000);
        return String.valueOf(number);
    }
}
