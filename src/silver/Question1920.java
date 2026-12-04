import java.util.*;
import java.io.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        int N = Integer.parseInt(br.readLine());
        int[] arr1 = new int[N];
        StringTokenizer st1 = new StringTokenizer(br.readLine());
        for(int i=0; i<N; i++) {
            arr1[i] = Integer.parseInt(st1.nextToken());
        }
        Arrays.sort(arr1);
        int M = Integer.parseInt(br.readLine());
        StringTokenizer st2 = new StringTokenizer(br.readLine());
        while(M-->0) {
            if(Arrays.binarySearch(arr1, Integer.parseInt(st2.nextToken()))>=0) { // 존재 O
                sb.append("1").append('\n');
            } else { // 존재 X
                sb.append("0").append('\n');
            }
        }
        System.out.println(sb);
    }
}