import java.text.NumberFormat;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("principal: ");
        int principal = scanner.nextInt();

        System.out.print("annual interest rate: ");
        float annualInterestRate = scanner.nextFloat();
        float monthlyInterestRate = annualInterestRate /100 / 12;

        System.out.print("period (years): ");
        byte period = scanner.nextByte();
        int n = period * 12;

        double mortgage = principal * (monthlyInterestRate
                * Math.pow(1+monthlyInterestRate,n)) /
                (Math.pow(1 + monthlyInterestRate, n) - 1);
        NumberFormat numberFormat = NumberFormat.getCurrencyInstance();
        System.out.println("mortgage is: "+numberFormat.format(mortgage));

////    double mortgage = principal * (r
//              * Math.pow(1 + r, n)) /
//                (Math.pow(1 + r, n) - 1);

        System.out.println("mortgage: " + mortgage);

    }
}