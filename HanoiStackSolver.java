import java.util.Stack;

public class HanoiStackSolver {

    static class Frame {

        int n;
        char source;
        char auxiliary;
        char target;

        Frame(int n, char source, char auxiliary, char target) {
            this.n = n;
            this.source = source;
            this.auxiliary = auxiliary;
            this.target = target;
        }

    }

    public static void solve(int rings) {

        Stack<Frame> stack = new Stack<>();

        stack.push(new Frame(rings, 'A', 'B', 'C'));

        while (!stack.isEmpty()) {

            Frame current = stack.pop();

            if (current.n == 1) {
                System.out.println("Move disk 1 from " +
                        current.source + " to " +
                        current.target);
                continue;
            }

            stack.push(new Frame(
                    current.n - 1,
                    current.auxiliary,
                    current.source,
                    current.target
            ));

            stack.push(new Frame(
                    1,
                    current.source,
                    current.auxiliary,
                    current.target
            ));

            stack.push(new Frame(
                    current.n - 1,
                    current.source,
                    current.target,
                    current.auxiliary
            ));
        }
    }

}