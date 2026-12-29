import java.util.*;
import java.io.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        Set<String> set = new HashSet<>();
        List<String> result = new ArrayList<>();

        for(int i=0; i<N; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            String name = st.nextToken();
            String enterLeave = st.nextToken();
            if(enterLeave.equals("enter")) {
                set.add(name);
            } else if(enterLeave.equals("leave")) {
                set.remove(name);
            }
            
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
        for(String name : result) {
            sb.append(name).append('\n');
        }
        System.out.println(sb);
    }
}