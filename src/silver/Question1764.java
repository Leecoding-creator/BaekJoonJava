import java.util.*;
import java.io.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        Set<String> set = new HashSet<>();
        List<String> result = new ArrayList<>();

        for(int i=0; i<N; i++) {
            set.add(br.readLine());
        }
        for(int i=0; i<M; i++) {
            String s = br.readLine();
            if(set.contains(s)) {
                result.add(s);
            }
        }
        Collections.sort(result);
        StringBuilder sb = new StringBuilder();
        sb.append(result.size()).append('\n');
        for(int i=0; i<result.size(); i++) {
            sb.append(result[i]).append('\n');
        }
        System.out.println(sb);
    }
}