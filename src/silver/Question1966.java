import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        int T = Integer.parseInt(br.readLine().trim());

        while (T-->0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            int M = Integer.parseInt(st.nextToken());

            Deque<Integer> queue = new ArrayDeque<>();
            int[] priority = new int[N]; // priority[번호] = 중요도
            int[] count = new int[10];   // 중요도별 남은 문서 수

            st = new StringTokenizer(br.readLine());
            for (int i = 0; i < N; i++) {
                priority[i] = Integer.parseInt(st.nextToken());
                queue.add(i);            // 번호만 넣음
                count[priority[i]]++;
            }

            int printed = 0;
            while (true) {
                int num = queue.poll();  // 꺼낸 문서 번호
                int p = priority[num];   // 그 문서의 중요도

                boolean higherExists = false;
                for (int k = p + 1; k <= 9; k++) {
                    if (count[k] > 0) {
                        higherExists = true;
                        break;
                    }
                }

                if (higherExists) {
                    queue.add(num);      // 뒤로 보냄
                } else {
                    printed++;           // 인쇄
                    count[p]--;
                    if (num == M) {
                        sb.append(printed).append('\n');
                        break;
                    }
                }
            }
        }
        System.out.print(sb);
    }
}