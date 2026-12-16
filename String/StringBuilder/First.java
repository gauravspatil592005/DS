
public class First {
    public static void main(String[] args) {
        StringBuilder sb=new StringBuilder("gaurav");
    sb.setCharAt(0,'Y');
    System.out.println(sb);

    sb.deleteCharAt(0);
    System.out.println(sb);

    sb.insert(0,'s');
    System.out.println(sb);

    
    }
}
