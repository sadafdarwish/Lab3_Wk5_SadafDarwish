package COM.SD.WEEK1;

import java.util.Scanner;

public class Addition {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter the first No.: ");
            int no1 = sc.nextInt();

            System.out.print("Enter the second No.: ");
            int no2 = sc.nextInt();

            int sum = no1 + no2;
            System.out.printf("Sum is: %d%n", sum);
        }
    }
}
