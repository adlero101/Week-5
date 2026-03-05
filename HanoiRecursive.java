public class HanoiRecursive {

    public static void solve(int rings, char source, char auxiliary, char target) {

        if (rings == 1) {
            System.out.println("Move disk 1 from " + source + " to " + target);
            return;
        }

        solve(rings - 1, source, target, auxiliary);

        System.out.println("Move disk " + rings + " from " + source + " to " + target);

        solve(rings - 1, auxiliary, source, target);
    }

}