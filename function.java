import java.util.*;
public class function {
    //yaha ayegafunction of print my name void because nothing to return

    public static void printmyname(String name){
         System.out.println(name); 
         return;
    }
    public static void main(String[] args){
        //how to define function
        //returntype function name(type arg1,type arg2){
        //operations}
        //if function return type is void then it would not return anything public and static are keywords jo har function kee age likha jata hai like oops mai padhenge 
        //function name could be anything but. keyword 
        //every input of a fucntion is known as argument int,float,boolean etc
         //example of a function returning a name 
        Scanner sc =new Scanner(System.in);
        String name= sc.next();

        printmyname("HELLO:"+name);

        }
}
//ALL FUNCTIONS ARE STROED IN FORMAT OF THE STACK AUR KISI BHI EK CHEEZ KO STORE KARTE HAI USKO STACK FRAME KEHTE HAI
//