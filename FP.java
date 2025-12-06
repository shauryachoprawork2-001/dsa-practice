import java.util.*;
public class FP {
    public  static int sumi(int a,int b,int c){
            int sum=(a+b+c)/3;
            return sum;

    }public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("a: ");
        int a=sc.nextInt();
        System.out.print("b: ");
        int b=sc.nextInt();
        System.out.print("c: ");
        int c=sc.nextInt();
        int sum=sumi(a,b,c);
        System.out.print("sum:"+sum);
        
        

    }
}
