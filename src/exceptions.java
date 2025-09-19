public class exceptions {
    public static void main(String[] args) {
        int a = 55;
        int b = 0;
        int divide = a/b;
        try{
            System.out.println(divide);

        } catch (ArithmeticException e) {
            System.out.println(e);

        }

    }
}
