// import java.util.*;
// public class PAIRARRAY {
//     public static void printPairs(int numbers[]){
//         for(int i=0;i<numbers.length;i++){
//             int curr=numbers[i];
//             for(int j=i+1;j<numbers.length;j++){
//                 System.out.print("("+curr +"," +numbers[j]+ ")");
//             }
//             System.out.println();
//         }
//     }
//     public static void main(String args[]){
//         int numbers[]={2,4,6,8,10,12,14,16,9564};
//         printPairs(numbers);
//     }
// }

import java.util.*;
public class PAIRARRAY{
    public static void printPairs(int numbers[]){
        for(int i=0;i<numbers.length;i++){
            int curr=numbers[i];
            for(int j=i+1;j<numbers.length;j++){
                System.out.print("("+curr+","+numbers[j]+")");
            }
            System.out.println();
        }
    }
    public static void main(String args[]){
        int numbers[]={2,4,6,8,10,12,14,16};
        printPairs(numbers);
    }
}
