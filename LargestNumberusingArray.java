import java.util.*;
public class LargestNumberusingArray {
    public static int  getLargest(int numbers[]){
        int largest=Integer.MIN_VALUE;
        for(int i=0;i<numbers.length;i++){
            if(largest<numbers[i]){
                largest=numbers[i];
            }
        }
        return largest;
    }
    public static void main(String args[]){
        int numbers[]={9,6,1,25,87,94};
        System.out.println("largest value is :"+getLargest(numbers));
    }

}
