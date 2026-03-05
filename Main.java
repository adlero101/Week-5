public class Main {

    public static void main(String[] args) {

        int rings = 3;

        System.out.println("Recursive Solution:");
        HanoiRecursive.solve(rings, 'A', 'B', 'C');

        System.out.println("\nStack-Based Solution:");
        HanoiStackSolver.solve(rings);

    }

}