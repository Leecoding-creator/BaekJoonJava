import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        Deque<Integer> queue = new ArrayDeque<>();
        int N = Integer.parseInt(br.readLine());

        while (N-- > 0) {
            queue.push(N + 1);
        }

        boolean b = true;
        while (queue.size() != 1) {
            if (b) {
                queue.poll();
            } else {
                queue.add(queue.poll());
            }
            b = !b;
        }

        System.out.println(queue.poll());
    }
}