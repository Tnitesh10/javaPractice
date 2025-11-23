// import java.util.*;
// public class KADANES {
//     public static void kadanes(int numbers[]){
//         int ms=Integer.MIN_VALUE;
//         int cs=0;
//         for(int i=0;i<numbers.length;i++){
//             cs=cs+numbers[i];
//             if(cs<0){
//                 cs=0;
//             }
//             ms=Math.max(cs,ms);
//         }
//         System.out.println("our max subarray is: " +ms);
//     }
//     public static void main(String args[]){
//         int numbers[]={-2,-3,4,-1,-2,1,5,-3};
//         kadanes(numbers);
//     }
// }


// import java.util.*;
// public class KADANES{
//     public static void kadanes(int numbers[]){
//         int ms=Integer.MIN_VALUE;
//         int cs=0;
//         for(int i=0;i<numbers.length;i++){
//             cs=cs+numbers[i];
//             if(cs<0){
//                 cs=0;
//             }
//             ms=Math.max(cs,ms);
//         }
//         System.out.println("our max subarrays is : " +ms);
//     }
//     public static void main(String args[]){
//         int numbers[]={2,4,6,8,10,12,14};
//         kadanes(numbers);
//     }
// }

// import java.util.*;
// public class KADANES{
//     public static void kadanes(int numbers[]){
//         int ms=Integer.MIN_VALUE;
//         int cs=0;
//         for(int i=0;i<numbers.length;i++){
//             cs=cs+numbers[i];
//             if(cs<0){
//                 cs=0;
//             }
//             ms=Math.max(cs,ms);
//         }
//         System.out.println("our max subarrays is :  " +ms);

//     }
//     public static void main(String args[]){
//         int numbers[]={2,4-6,-8,6,-14,6,3,2,-1};
//         kadanes(numbers);
//     }
// }

import java.util.*;
public class KADANES{
    public static void kadanes(int numbers[]){
        int ms=Integer.MIN_VALUE;
        int cs=0;
        for(int i=0;i<numbers.length;i++){
            cs=cs+numbers[i];
            if(cs<0){
                cs=0;
            }
            ms=Math.max(cs,ms);
        }
        System.out.println("our max subarrays is : "+ms);
    }
    public static void main(String args[]){
        int numbers[]={1,-6,5,-3,8,-9,5,6,-10};
        kadanes(numbers);
    }
}