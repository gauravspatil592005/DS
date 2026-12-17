public class Rev {
    public static void main(String[] args) {
       StringBuffer sb=new StringBuffer("hello"); 
    //    for (int i = 0; i < sb.length()/2; i++) {
    //        int front=i;
    //        int back=sb.length()-1-i;
           
    //       char frontChar=sb.charAt(front);
    //          char backChar=sb.charAt(back);

    //          sb.setCharAt(front, backChar);
    //          sb.setCharAt(back, frontChar);
    //    }
    sb.reverse();
    
       System.out.println(sb);

    // Reverse String using StringBuilder 
    }
}
