// Define a class compound that offers the functionaity  to calulate interest as follows: principal[((1+ rate/100)^time) - 1]

import java.util.*;
// import java.lang.Math;

class compound{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the principal amount: ");
        double principal = sc.nextDouble();
        System.out.println("Enter the rate of interest: ");
        double rate = sc.nextDouble();
        System.out.println("Enter the time in years: ");
        double time = sc.nextDouble();
        double interest = principal * (Math.pow((1 + rate / 100), time) - 1);
        System.out.println("The compound interest is: " + interest);    

        sc.close();
    }
}