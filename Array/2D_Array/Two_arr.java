import java.util.Scanner;

public class Two_arr {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int row = sc.nextInt();
        int column = sc.nextInt();
        int[][] arr = new int[row][column];

        // take a input
        // rows
        for (int i = 0; i < row; i++) {
            // column
            for (int j = 0; j < column; j++) {
                arr[i][j] = sc.nextInt();
            }

        }
        // output
        // for (int i = 0; i < row; i++) {
        //     for (int j = 0; j < column; j++) {
        //         System.out.print(arr[i][j] + "  ");
        //     }
        //     System.out.println();
        // }w2w32
        int Y=sc.nextInt();
        for(int i=0;i<row;i++){
              for(int j=0;i<column;j++){
            if(arr[i][j]==Y){
System.out.println("index"+i+","+j);
            }
        }
    }
}
}