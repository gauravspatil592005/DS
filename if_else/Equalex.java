
import java.util.Scanner;

public   class Equalex{
public static void main(String[] args) {
    Scanner sc= new Scanner(System.in);
    int a  = sc.nextInt();
    int b  = sc.nextInt();

    if(a==b){
        System.out.println("equal");
    }
    else if(a>b){
        System.out.println("a grether than");
    }
    else{
        System.out.println("b less than");
    }
}
}