import java.util.*;
public class LargestNum {
    public static void main(String args[]){
        //int A=13, B=8,C=6;
        Scanner sc=new Scanner(System.in);
        int A=sc.nextInt();
        int B=sc.nextInt();
        int C=sc.nextInt();
        if((A>B)&&(A>C)){
            System.out.println("largest is A");
        }
        else if(B>C){
            System.out.println("larest is B");
        }
        else{
            System.out.println("largest is C");
        }
    }
}
