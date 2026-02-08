public class Calculator {

    // add 
    public static int add(int a, int b) {
        return a + b;
    }

    // multiply 
    public static int multiply(int a, int b) {
        return a * b;
    }

    // square 
    public static int square(int a) {
        return a * a;
    }

    public static void main(String[] args) {

        // 1. (3 * 4 + 5 * 7)^2
        
        int part1 = multiply(3, 4);
        int part2 = multiply(5, 7);
        int result1 = square(add(part1, part2));
        System.out.println("Result 1: " + result1);

        // 2. (4 + 7)^2 + (8 + 3)^2
        int firstSquare = square(add(4, 7));
        int secondSquare = square(add(8, 3));
        int result2 = add(firstSquare, secondSquare);
        System.out.println("Result 2: " + result2);
    }
}
