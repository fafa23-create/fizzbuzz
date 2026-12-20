package fizzbuzz;

public class Main
{
    private static final int MAX = 100;
    public static void main(String[] args)
    {
        for (int i = 1; i <= MAX; i++) {
            System.out.println(FizzBuzz.convert(i));
        }
    }
}