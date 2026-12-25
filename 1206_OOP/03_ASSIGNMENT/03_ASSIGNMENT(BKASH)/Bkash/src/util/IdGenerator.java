package util;

public class IdGenerator {
    private static int counter = 1000;

    public static String nextId(){
        counter++;
        return "TXN" + counter;
    }
}
