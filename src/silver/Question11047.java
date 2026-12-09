import java.util.*;
import java.io.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());
        int[] arr = new int[N];

        while(--N>=0) { // 역순으로 정렬
            arr[N] = Integer.parseInt(br.readLine());
        }
        int count = 0;
        int index = 0;
        while (K!=0) { // 남은 수가 0이 될 때까지 반복
            if(arr[index]>K) { // 남은 수가 나누는 수보다 작은 경우
                index++;
            } else {
                count += K / arr[index];
                K %= arr[index];
            }
        }
        System.out.println(count);
    }
}