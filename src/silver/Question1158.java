import java.io.*;
import java.util.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());
        Deque<Integer> dq = new ArrayDeque<>();
        StringBuilder sb = new StringBuilder();
        
        for(int i=1; i<=K; i++) {
            dq.add(i);
        }

        sb.append('<');
        while(!dq.isEmpty()) {
            for(int i=1; i<K; i++) { //K-1번 반복
                dq.add(dq.poll());
            }
            sb.append(dq.poll());
            if(!dq.isEmpty()) {
                sb.append(", ");
            }
        }
        sb.append('>');
        System.out.println(sb);
    }
}