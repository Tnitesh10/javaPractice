// public class Function1 {
//     public static void main(String args[]){
//         //swap
//         int a=5;
//         int b=10;

//         int temp=a;
//         a=b;
//         b=temp;
//         System.out.println("a = "+a);
//         System.out.println("b = "+b);
//     }
// }


//FIND PRODUCT OF a&b USING FUNCTION

// public class Function1{
//     public static int multiply(int a,int b){
//         int product=a*b;
//         return product;
//     }
//     public static void main(String args[]){
//         int a=3;
//         int b=5;
//         int prod=multiply(a,b);
//         System.out.println("a*b= "+prod);
//     }
// }



// FACTORIAL of N


//  public class Function1{
//     public static int factorial(int n){
//         int f=1;
//         for(int i=1;i<=n;i++){
//             f=f*i;
//         }
//         return f;
//     }
//     public static void main(String args[]){
//         System.out.println(factorial(4));
//     }
// }





// BINOMIAL COEFICIENT

// public class Function1{
//     public static int factorial(int n){
//         int f=1;
//         for(int i=1;i<=n;i++){
//             f=f*i;
//         }
//         return f;
//     }

//     public static int binCoeff(int n,int r){
//         int fact_n=factorial(n);
//         int fact_r=factorial(r);
//         int fact_nmr=factorial(n-r);

//         int binCoeff=fact_n/(fact_r* fact_nmr);
//         return binCoeff;
//     }

//     public static void main(String args[]){
//         System.out.println(binCoeff(10,5));
//     }
// }



// METHOD OVERLOADING
// public class Function1{
//     public static int sum(int a,int b){
//         return a+b;
//     }
//     public static float sum(float a,float b){
//         return a+b;
//     }
//     public static void main(String args[]){
//         System.out.println(sum(5,3));
//         System.out.println(sum(3.7f,7.3f));
//     }
// }


// USING FUNCTION WE TRY TO PRINT  PRIME NUMBER..--...


public class Function1{
    public static boolean isPrime(int n){
        boolean isPrime=true;
        for(int i=2;i<=n-1;i++){
            if(n%i==0){
                isPrime=false;
                break;
            }
        }
        return isPrime;
    }
    
    public static void primesInRange(int n){
        for(int i=2;i<=n;i++){
            if(isPrime(i)){
                System.out.print(i+" ");
            }
        }
        System.out.println();
    }
    public static void main(String args[]){
        primesInRange(20);
    }
}