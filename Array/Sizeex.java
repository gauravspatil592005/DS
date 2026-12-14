import java.util.Scanner;

public class Sizeex {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();

        int number[] = new int[size];
        for (int i = 0; i < size; i++) {
            number[i] = sc.nextInt();
        }
        for (int i = 0; i < size; i++) {
            System.out.println(number[i]);
        }
         int Y = sc.nextInt();
        for(int i=0;i<number.length;i++){
            if(number[i]==Y){
System.out.println("found the index"+i);
            }
        }
    }
}