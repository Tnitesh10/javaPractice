// import java.util.*;
// public class Function {
//     // public static void printHelloWorld(){
//     //     System.out.println("Hello World");
//     //     System.out.println("Hello");
//     // }
//     public static int calculateSum(int num1,int num2){
//         int sum=num1+num2;
//         return sum;
//     }
//     public static void main(String args[]){
//         Scanner sc=new Scanner(System.in);
//         int a=sc.nextInt();
//         int b=sc.nextInt();
//         int sum=calculateSum(a,b);
//         System.out.println("sum is: " +sum);
//     }
// }



// QUESTION 1:
//AVERAGE OF THREE NUMBERS

// import java.util.*;
// public class Function{
//     public static void main(String args[]){
//         Scanner sc=new Scanner(System.in);
//         System.out.println("Enter the first number: ");
//         double x=sc.nextDouble();
//         System.out.println("Enter the second nuber: ");
//         double y=sc.nextDouble();
//         System.out.println("Enter the third number: ");
//         double z=sc.nextDouble();
//         System.out.println("Average of three number is "+average(x,y,z)+"\n");

//     }
//     public static double average(double x,double y,double z){
//         return(x+y+z)/3;
//     }
// }


// QUESTION 2......
//CHECK INTEGER I =S EVEN OR ODD
// import java.util.*;
// public class Function {
    
      
//     public static void main(String[] args){
//         Scanner sc=new Scanner(System.in);
//         int num;
//         System.out.print("Enter an integer: ");
//         num =sc.nextInt();

//         if(isEven(num)){
//             System.out.println("Number is even");
//         }else{
//             System.out.println("Number is odd");
//         }
//     }
//     public static boolean isEven(int number){
//         if(number%2==0){
//             return true;
//         }
//         else{
//             return false;
//         }
//     }
// }


// QUESTION 3... CHECK NUMBER IS PALINDROME OR NOT....


// import java.util.*;
// public class Function{
//     public static void main(String args[]){
//         System.out.println("Enter a number : ");
//         Scanner sc= new Scanner(System.in);
//         int palindrome=sc.nextInt();

//         if(isPalindrome(palindrome)){
//             System.out.println("Number : " + palindrome + "is a palindrome");

//         }else{
//             System.out.println("Number : "+ palindrome +"is not a palindrome");
//         }
//     }

//     public static boolean isPalindrome(int number){
//         int palindrome=number;
//         int reverse=0;

//         while(palindrome!=0){
//             int remainder=palindrome%10;
//             reverse=reverse*10+remainder;
//             palindrome=palindrome/10;
//         }
//         if(number == reverse){
//             return true;
//         }
//         return false;
//     }
// }


// question 5 sum of digit in an integer..

import java.util.*;
public class Function{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter an integer: ");
        int digits=sc.nextInt();
        System.out.println("the sum is "+sumDigits(digits));
    }

    public static int sumDigits(int n){
        int sumOfDigits=0;
        while(n>0){
            int lastDigit=n%10;
            sumOfDigits +=lastDigit;
            n/= 10;
        }
        return sumOfDigits;
    }

}