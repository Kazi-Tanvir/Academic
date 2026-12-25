package util;

public class Validator {
    public static boolean isValidName(String name){
        return name!= null && !name.trim().isEmpty();
    }
    public static boolean isValidPhone(String phone){
        return phone!= null && phone.matches("01\\d{9}");
    }
    public static boolean isValidNid(String nid){
        return nid!= null && nid.matches("\\d{10}|\\d{13}|\\d{17}");
    }
    public static boolean isValidPin(String pin){
        return pin!= null && pin.matches("\\d{5}");
    }
    public static boolean isPositiveAmount(double amount){
        return amount > 0;
    }
}
