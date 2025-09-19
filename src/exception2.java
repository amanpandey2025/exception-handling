public class exception2 {
    public static void main(String[] args) {
        int[] numeritor = {88,99,33,66,4,5};
        int[] denominator = {2,3,0,33,2,5};
        for (int i = 0; i < numeritor.length; i++) {
            System.out.println(divide(numeritor[i],denominator[i]));
            
        }
        System.out.println("exception ke bad wala chl rha he ");
    }

    public static int divide(int a,int b) {
        try{
            return a/b;
        }catch (ArithmeticException e){
            System.out.println(e);
            return -1;
        }

    }
}
