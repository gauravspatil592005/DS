public class Arrayrev {
    public static void main(String[] args) {
        int[] arr = { 3, 4, 5, 6 };

       for (int i = 0; i < arr.length ; i++) {
    int j = arr.length - 1 - i;

    int temp = arr[i];
    arr[i] = arr[j];
    arr[j] = temp;
// } {
//             // for (int j = 1; j < arr.length-1 ; j--) {
//             int j = arr.length-1-i;
//                int temp= arr[i];
//                arr[i]=arr[j];
//                arr[j]=temp;
//             // }
//         }
        for(int value:arr){
            System.out.println(value);
        }
    }
}
}
