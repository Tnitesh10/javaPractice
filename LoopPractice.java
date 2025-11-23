// import java.util.*;
// public class LoopPractice {
//     public static void main(String args[]){
//         Scanner sc=new Scanner(System.in);

//         int number;
//         int choice;
//         int evenSum=0;
//         int oddSum=0;

//         do{
//             System.out.print("Enter the number");
//             number =sc.nextInt();

//             if(number%2==0){
//                 evenSum +=number;

//             }else{
//                 oddSum +=number;
//             }

//             System.out.print("Do you want to comtinue? Press 1 for yes or 0 for no");

//             choice=sc.nextInt();
//         }while(choice==1);

//         System.out.println("Sum of even numbers:"+evenSum);
//         System.out.println("Sum of odd numbers: "+oddSum);
//     }
// }


//QUESTION 2
// import java.util.*;
// public class LoopPractice{
//     public static void main(String args[]){
//         Scanner sc=new Scanner(System.in);
//         int num;
//         int fact=1;
//         System.out.print("Enter any positive integer");
//         System.out.println();
//         num=sc.nextInt();
//         for(int i=1;i<=num;i++){
//             fact*=i;
//         }

//         System.out.println("Factorial: "+fact);

//     }
// }



//QUESTION 3 MULTIPLICATION FACTOR

import java.util.*;
public class LoopPractice{
    public static void printMultiplicationTable(int number){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number");
        int n=sc.nextInt();
        for(int i=1;i<=10;i++){
            System.out.println(n +" * "+i+" = "+n*i);
        }
    }
    public static void main(String args[]){
        printMultiplicationTable(504);
    }
}
