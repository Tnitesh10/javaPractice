//USING FOR LOOP


// public class Loop2 {
//     public static void main(String args[]){
//         for(int i=1;i<=10;i++){
//             System.out.println("Hello World");
//         }
//     }
// }




//      REVERSE THE GIVEN NUMBER 



// public class Loop2{
//     public static void main(String args[]){
//         int n=10899;
//         int rev=0;
//         while(n>0){
//             int lastdigit=n%10;
//             rev=(rev*10)+lastdigit;
//             n=n/10;

//         }
//         System.out.println(rev);
//     }
// }


///     uSING DO WHILE lOOP


// public class Loop2{
//     public static void main(String args[]){
//         int counter=1;
//         do{
//             System.out.println("Hello World");
//         }while(counter <=10);
//     }
// }


// BREAK STATEMENT


// public class Loop2{
//     public static void main(String args[]){
//         int i =1;
//         for(i=1 ;  i<=5;  i++){
//             if(i==3){
//                 break;
//             }
//             System.out.println(i);
//         }
//         System.out.println("i am out of the loop");
//     }
// }



// CONTINUE STATEMENT

import java.util.*;
public class Loop2{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        do{
            System.out.println("Enter your number");
            int n=sc.nextInt();
            if(n%10==0){
                continue;
            }
            System.out.println(n);
        }while(true);
    }
}