// import java.util.*;
// public class Pattern {
//     public static void main(String args[]){

//         for (int line=1;line<=4;line++){
//             for(int star=1;star<=line;star++){
//                 System.out.print("*");
//             }
//           System.out.println();
//         }
//     }
// }


// HOLLOW RECTANGLE PATTERN...
public class Pattern{
    public static void hollow_rectangle(int totRows,int totCols){
        for(int i=1;i<= totRows;i++){
            for(int j=1;j<=totCols;j++){
                if(i=1 || i==totRows||j==1 || j==totCols){

                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }

    public static void main(String args[]){
        hollow_rectangle(4,5);
    }
}



