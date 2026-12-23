import java.util.*;
import java.io.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String s = br.readLine();
        char[] c = s.toCharArray();
        
        Arrays.sort(c);
        StringBuilder sb = new StringBuilder();
        for(int i=0; i<c.length; i++) {
            sb.append(c[i]);
        }
        sb.reverse();
        System.out.println(sb);
    }
}