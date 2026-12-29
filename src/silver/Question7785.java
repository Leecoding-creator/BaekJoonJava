import java.util.*;
import java.io.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        Set<String> set = new HashSet<>();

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
        List<String> result = new ArrayList<>(set);
        Collections.sort(result, Collections.reverseOrder());
        StringBuilder sb = new StringBuilder();
        for(String name : result) {
            sb.append(name).append('\n');
        }
        System.out.println(sb);
    }
}