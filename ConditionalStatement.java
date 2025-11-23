// // import java.util.*;

// // public class ConditionalStatement {
// //     public static void main(String args[]){
// //         int age =2;
// //         if(age>18){
// //             System.out.println("Adult:drive,vote,marriage");
// //         }
// //         else if(age>13 && age<18){
// //             System.out.println("Teenager");
// //         }
// //         else{
// //             System.out.println("child");
// //         }
// //     }
// // }

// import java.util.*;
// public class ConditionalStatement{
//     public static void main(String args[]){
//         Scanner sc =new Scanner(System.in);
//         int n=sc.nextInt();
//         if(n%2==0){
//             System.out.println("Even");
//         }
//         else{
//             System.out.println("odd");
//         }
//     }
// } 

//Tax Calculator


import java.util.*;
 public class ConditionalStatement{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int income=sc.nextInt();
        int tax;
        if(income<500000){
            tax=0;
        }
        else if(income>= 500000&& income<1000000){
            tax=(int)(income *0.2);
        }
        else{
            tax=(int)(income*0.3);
        }

        System.out.println("your tax is: "+tax);
    }
 }