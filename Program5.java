/** (Q5-a)public class Program5 {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;
        int c = 30;

        a = a + b + c;
        b = a - (b + c);
        c = a - (b + c);
        a = a - (b + c);
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
    }
}
*/
//(Q5-b)

public class Program5{
    public static void main(String[] args) {
        int a = 10;
        int b = 20;
        int c = 30;
        int temp = a;

        a = c ;
        c = b;
        b = temp;

        System.out.println(a);
        System.out.println(b);
        System.out.println(c);

    }
}