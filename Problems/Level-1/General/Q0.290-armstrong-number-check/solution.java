/**
 * Problem: Q0.290 - Armstrong Number Check
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2027-01-02
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum =0;
        int temp =n;
        int powercount =0;
        int num = n;
        while(num>0)
          {
            powercount++;
            num = num/10;
          }
       while(n>0)
          {
            int power = 1;
            for(int i = 1;i<=powercount;i++){
            power=power*(n%10);
          }
            sum=sum+power;
            n=n/10;
          }
      if(temp==sum)
        System.out.println("Yes");
      else
        System.out.println("No");
    }
}
