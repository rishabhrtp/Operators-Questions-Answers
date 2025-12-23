public class Program8 {
    public static void main(String[] args) {
        int n = 12345;
        int lastdigit = n-(n/10)*10;
/**        lastdigit = 12345-12340;
                     = 5
 */
        System.out.println(lastdigit);
    }
}
