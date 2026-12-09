public class Practical1 {
    public static void main(String[] args) {
        // command-line argument
        if (args.length > 0)
            System.out.println("Argument: " + args[0]);
        else
            System.out.println("No argument given");

        // variables + operators
        int a = 10, b = 250;
        int sum = a + b;
        System.out.println("Sum: " + sum);

        // if-else
        if (b % 2 == 0)
            System.out.println(b + " is even");
        else
            System.out.println(b + " is odd");

        // array + for + switch
        int[] nums = {10, 20, 30};
        for (int n : nums) {
            switch (n) {
                case 10: System.out.println(n + " -> Low"); break;
                case 30: System.out.println(n + " -> High"); break;
                default: System.out.println(n + " -> Middle");
            }
        }
    }
}