import java.util.*;
import java.io.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int T = Integer.parseInt(br.readLine());
        String[] s = new String[T];
        StringBuilder sb = new StringBuilder();

        for(int i=0; i<T; i++) {
            s[i] = br.readLine();
        }

        Arrays.sort(s, (a, b) -> (a.length() != b.length()) ? a.length() - b.length() : a.compareTo(b)); 
        String preString = "";
        for(String st : s) {
            if(!preString.equals(st)) {
                sb.append(st).append('\n');
            }
            preString = st;
        }
        System.out.println(sb);
    }
}
