public class stringbulider {
    public static void main(String[] args){
        StringBuilder sb = new StringBuilder("hello");
//        System.out.println(sb);
//
//        sb.append("hii");
//        System.out.println(sb);
//        sb.delete(12,15);
//        System.out.println(sb.length());
//        System.out.println(sb.reverse());
        for(int i = 0 ; i<sb.length()/2 ; i++){
            int front = i;
            int back = sb.length() - 1 -i;

            char frontChar = sb.charAt(front);
            char backChar = sb.charAt(back);

            sb.setCharAt(front , backChar);
            sb.setCharAt(back , frontChar);
        }
        System.out.println(sb);
    }
}
