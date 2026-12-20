package Sheet1;

import java.util.Scanner;

public class ProblemY {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        long A = sc.nextLong();
        long B = sc.nextLong();
        long C = sc.nextLong();
        long D = sc.nextLong();
        long ans = (A%100)*(B%100)*(C%100)*(D%100);
        ans = ans%100;
        System.out.printf("%02d", ans);
    }

}
