import java.io.*;
import java.util.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        Deque<Integer> dq = new ArrayDeque<>();
        StringBuilder sb = new StringBuilder();
        while(N-->0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            switch(st.nextToken()) {
                case "push_front" :
                    dq.push(Integer.parseInt(st.nextToken()));
                    break;
                case "push_back" :
                    dq.add(Integer.parseInt(st.nextToken()));
                    break;
                case "pop_front" :
                    sb.append(dq.isEmpty()?"-1":dq.poll()).append('\n');
                    break;
                case "pop_back" :
                    sb.append(dq.isEmpty()?"-1":dq.pollLast()).append('\n');
                    break;
                case "size" :
                    sb.append(dq.size()).append('\n');
                    break;
                case "empty" :
                    sb.append(dq.isEmpty()?"1":"0").append('\n');
                    break;
                case "front" :
                    sb.append(dq.isEmpty()?"-1":dq.peek()).append('\n');
                    break;
                case "back" :
                    sb.append(dq.isEmpty()?"-1":dq.peekLast()).append('\n');
                    break;
            }
        }
        System.out.println(sb);
    }
}