// import java.util.*;
// public class Practicesession {
//     public static void main(String args[]){
//         double temp =15;
//         if(temp>100){
//             System.out.println("you have fever");
//         }
//         else{
//             System.out.println("you dont have fever");
//         }
//     }
// }


//QUESTION 3 PRINT WEEK DAYS
import java.util.*;
public class Practicesession{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter week number (1-7 :)");
        int week=sc.nextInt();
        switch(week){
            case 1:System.out.println("Monday");
            break;
            case 2:System.out.println("Tuesday");
            break;
            case 3:System.out.println("Wednesday");
            break;
            case 4:System.out.println("Thursday");
            break;
            case 5:System.out.println("Friday");
            break;
            case 6:System.out.println("Saturday");
            break;
            case 7:System.out.println("Sunday");
            break;

            default:System.out.println("not possible to occour");
        }
    }
}