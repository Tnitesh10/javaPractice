public class HollowRhombuspattern {
    public static void hollow_rhombus(int n){
        for(int i=1;i<=n;i++){
            for(int j=i;j<=(n-1);j++){
                System.out.print(" ");
            }
            for(int j=1;j<=n;j++){
                if(i==1 || i==n || j==1 ||j==n){
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
    public static void main(String args[]){
        hollow_rhombus(7);
    }
}                        