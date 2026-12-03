import java.util.*;
import java.io.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        StringTokenizer st;
        Deque<Integer> stack = new ArrayDeque<>();
        int N = Integer.parseInt(br.readLine());
        while(N-->0) {
            String s = br.readLine();
            st = new StringTokenizer(s);
            switch(st.nextToken()) {
                case "push" :
                    stack.push(Integer.parseInt(st.nextToken()));
                    break;
                case "pop" :
                    sb.append((stack.isEmpty())?"-1":stack.pop()).append('\n');
                    break;
                case "size" :
                    sb.append(stack.size()).append('\n');
                    break;
                case "empty" :
                    sb.append((stack.isEmpty())?"1":"0").append('\n');
                    break;
                case "top" :
                    sb.append((stack.isEmpty())?"-1":stack.peek()).append('\n');
                    break;
            }
        }
        System.out.print(sb);
        br.close();
    }
}