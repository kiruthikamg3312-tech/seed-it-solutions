/**
 * Problem: Q0.278 - Reverse Odd Length Words in Sentence
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-28
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
      String s = sc.nextLine();
      String []a = s.split(" ");
      for (int i =0;i<a.length;i++){
        if(a[i].length()%2==1){
          String rev = "";
          for(int j =a[i]. length()-1;j>=0;j--){
            rev=rev+ a[i].charAt(j);
          }
          a[i]= rev;
        }
      }
      System.out.println(String.join(" ",a));
    }
  
}
