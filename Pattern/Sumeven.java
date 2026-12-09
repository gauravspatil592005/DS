import java.util.Scanner;

public class Sumeven {
    public static void demo(int n) {
        int evenSum=0;
        int oddSum=0;
        for (int i = 0; i < n; i++) {
            if(i%2==0){
             evenSum=evenSum+i;
            }else{
                 oddSum=oddSum+i;
            }
            
        }
          System.out.println("no i even"+ evenSum);
        System.out.println("no i odd"+ oddSum);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number:");
        int n = sc.nextInt();
        demo(n);
        
    }
}
