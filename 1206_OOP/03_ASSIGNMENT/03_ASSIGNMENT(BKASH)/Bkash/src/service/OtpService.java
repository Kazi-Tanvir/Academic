package service;


import exception.InvalidOtpException;
import util.OtpGenerator;

import java.util.Scanner;

public class OtpService {
    public void verify(Scanner scanner) throws InvalidOtpException{
        String otp = OtpGenerator.generateOtp();

        for (int attempt = 1; attempt <= 3; attempt++){
            System.out.print("Enter OTP (" + otp + "): ");
            String entered = scanner.nextLine().trim();

            if (otp.equals(entered)) {
                System.out.println("Success : OTP verified.");
                return;
            }
            System.out.println("Failed : Wrong OTP. Attempts left: " + (3 - attempt));
        }
        throw new InvalidOtpException("Failed : OTP verification failed.");
    }
}
