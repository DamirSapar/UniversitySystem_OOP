package utils;
import java.util.Scanner;

public class Console {
    public static final Scanner SCANNER = new Scanner(System.in);

    public static void printHeader(String title) {
        System.out.println("\n=== " + title + " ===");
    }

    public static void printLine() {
        System.out.println("--------------------------------");
    }
}