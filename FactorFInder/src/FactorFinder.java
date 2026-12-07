import java.util.*;
public class FactorFinder {
    public static void main() {
        long num = Long.parseLong(IO.readln("Please enter a long to find factors for\n"));
        long time = System.nanoTime();
        ArrayList<Long> factors = new ArrayList<>();
        factors.add(1L);
        factors.add(num);
        for (long i = 2L; i < (long)Math.sqrt(num) + 1; i ++){
            if (num % i == 0) {
                factors.add(i);
            }
        }
        long endTime = System.nanoTime();
        factors.sort(null);
        IO.println("the factors of " + num + " are " + factors);
        IO.println("That took " + (double)(endTime-time)/1000000.0 + " milliseconds");
        IO.readln("Press enter to close this window");
    }
}
