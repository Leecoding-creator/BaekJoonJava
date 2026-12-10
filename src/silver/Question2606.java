import java.io.*;
import java.util.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int computer = Integer.parseInt(br.readLine());
        int line = Integer.parseInt(br.readLine());

        boolean[] num = new boolean[computer+1]; //false 자동 초기화
        boolean[][] adj = new boolean[computer+1][computer+1];
        num[1] = true;

        while(line-->0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int firstNum = Integer.parseInt(st.nextToken());
            int secondNum = Integer.parseInt(st.nextToken());

            adj[firstNum][secondNum] = true;
            adj[secondNum][firstNum] = true;
        }
        Deque<Integer> queue = new ArrayDeque<>();
        for(int i=1; i<=computer; i++) {
            if(adj[1][i]) {
                num[i] = true;
                queue.add(i);
            }
        }
        int count = -1;
        while(!queue.isEmpty()) {
            int cur = queue.poll();
            for(int i=1; i<=computer; i++) {
                if (adj[cur][i] && !num[i]) {
                    num[i] = true;
                    queue.add(i);
                }
            }
        }
        for(int i=1; i<=computer; i++) {
            if (num[i]) {
                count++;    
            }
        }
        System.out.println(count);
    }
}
