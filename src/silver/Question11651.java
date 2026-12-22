import java.util.*;
import java.io.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        int[][] point = new int[N][2];
        for(int i=0; i<N; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            point[i][0] = Integer.parseInt(st.nextToken());
            point[i][1] = Integer.parseInt(st.nextToken());
        }

        Arrays.sort(point, (a, b) -> (a[1]==b[1]) ? a[0]-b[0]:a[1]-b[1]);
        StringBuilder sb = new StringBuilder();
        for(int i=0; i<N; i++) {
            sb.append(point[i][0]).append(' ').append(point[i][1]).append('\n');
        }
        System.out.println(sb);
    }
}