package methods;
import java.util.Scanner;

public class Salary {

    public static void main(String[] args) {

        calculateSalary();

    }

    static void calculateSalary() {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your post (MD/CEO/MANAGER/HELPER):");
        String post = sc.nextLine().toUpperCase();

        double basic = 0;
        double bonusPercent = 0;

        switch(post) {

            case "MD":
                basic = 230000;
                bonusPercent = 20;
                break;

            case "CEO":
                basic = 250000;
                bonusPercent = 25.79;
                break;

            case "MANAGER":
                basic = 176000;
                bonusPercent = 16;
                break;

            case "HELPER":
                basic = 145900;
                bonusPercent = 9;
                break;

            default:
                System.out.println("Invalid post");
                return;

        }

        double bonus = basic * bonusPercent / 100;
        double total = basic + bonus;

        System.out.println("Basic salary = " + basic);
        System.out.println("Bonus = " + bonus);
        System.out.println("Total salary = " + total);

    }

}