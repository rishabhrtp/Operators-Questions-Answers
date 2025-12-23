/** public class Program3 {
    public static void main(String[] args) {
        int n=578;
        int digit = 3;
        // System.out.println((n/10^digit-1)%10);
        System.out.println((n/(int)Math.pow(10, digit-1 ))%10);
        System.out.println((n/(int)Math.pow(10, digit-2 ))%10);
        System.out.println((n/(int)Math.pow(10, digit-3 ))%10);
    }
}   */
public class Program3 {
   public static void main(String[] args) {
       int n = 578;

       int temp = n;
       int count = 0;

       while(temp > 0){
           count++;
           temp /= 10;
       }
       int divisor = 1;
       for(int i = 1; i < count; i++){
           divisor *= 10;
       }
       while(divisor > 0){
           int digit = n / divisor;
           System.out.println(digit);
           n = n % divisor;
           divisor = divisor / 10;
       }

   }
   }

