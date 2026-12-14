public class Even_odd {
    public static void main(String[] args) {
        int[] arr = { 2 };
        // int num = 3;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
                System.out.println("number is odd" + arr[i]);

            } else {
                System.out.println("even" + arr[i]);
            }

        }

    }
}
