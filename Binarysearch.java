import java.util.*;
public class Binarysearch {
    public static int binarySearch(int numbers[],int key){
        int start=0,end=numbers.length-1;
        while(start<=end){
            int mid=(start+end)/2;
            if(numbers[mid]==key){
                return mid;
            }
            if(numbers[mid]>key){
                start=mid+1;
            }else{
                end=mid-1;
            }
        }
        return -1;
    }
    public static void main(String args[]){
        int numbers[]={4,89,56,54,101,987,58,46,25,24};
        int key=24;
        System.out.println("index for key is: "+binarySearch(numbers, key));
    }
}
