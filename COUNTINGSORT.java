// public class COUNTINGSORT {
//     public static void countingSort(int arr[]){
//         int largest=Integer.MIN_VALUE;
//         for(int i=0;i<arr.length;i++){
//             largest=Math.max(largest,arr[i]);
//         }
//         int count[]=new int [largest+1];
//         for(int i=0;i<arr.length;i++){
//             count[arr[i]]++;
//         }
//         //sorting // algorith msigf
        
//         int j=0;
//         for(int i=0;i<count.length;i++){
//             while(count[i]>0){
//                 arr[j]=i;
//                 j++;
//                 count[i]--;
//             }
//         }
//     }
//     public static void printArr(int arr[]){
//         for(int i=0;i<arr.length;i++ ){
//             System.out.print(arr[i]+" ");
//         }
//         System.out.println();
//     }
//     public static void main(String args[]){
//         int arr[]={1,4,1,3,2,4,3,7};
//         countingSort(arr);
//         printArr(arr);
//     }
// }
public class COUNTINGSORT{
    public static void countingSort(int arr[]){
        int largest=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            largest=Math.max(largest,arr[i]);
        }
        int count[]=new int[largest+1];
        for(int i=0;i<arr.length;i++){
            count[arr[i]]++;
        }
        int j=0;
        for(int i=0;i<count.length;i++){
            while(count[i]>0){
                arr[j]=i;
                j++;
                count[i]--;
            }
        }
    }
    public static void printArr(int arr[]){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    public static void main(String args[]){
        int arr[]={1,2,9,1,5,1,9,6,5,4,1,2,3,8,11};
        countingSort(arr);
        printArr(arr);
    }
}