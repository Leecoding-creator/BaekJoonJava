import java.util.*;
import java.io.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        Map<String, Integer> map = new HashMap<>();
        String[] names = new String[N+1];
        for(int i=1; i<=N; i++) {
            String s = br.readLine();
            map.put(s, i);
            names[i] = s;
        }
        StringBuilder sb = new StringBuilder();
        while(M-->0) {
            String s = br.readLine();
            if (Character.isDigit(s.charAt(0))) {
                sb.append(names[Integer.parseInt(s)]).append('\n');
            } else if (Character.isDigit(s.charAt(0))) {
                sb.append(map.get(s)).append('\n');
            }
        }
        System.out.println(sb);
    }
}