import java.io.*;
import java.util.*;

class Main {
    static int lower(int[] arr, int num) {
        int lo = 0, hi = arr.length;
        while(lo < hi) { //lower
            int mid = (lo+hi)/2;
            if(arr[mid]>=num) { // num이 값보다 작거나 같음
                hi = mid;
            } else { // num이 값보다 큼
                lo = mid + 1;
            }
        }
        return lo;
    }

    static int upper(int[] arr, int num) {
        int lo = 0, hi = arr.length;
        while(lo < hi) { //upper
            int mid = (lo+hi)/2;
            if(arr[mid]>num) { // num이 값보다 작음
                hi = mid;
            } else { // num이 값보다 크거나 같음
                lo = mid + 1;
            }
        }
        return lo;
    }

    static int count(int[] arr, int num) { // 정렬 후 사용
        return upper(arr, num)-lower(arr, num);
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        int N = Integer.parseInt(br.readLine()); // 10
        String s1 = br.readLine(); //"6 3 2 10 10 10 -10 -10 7 3"
        int M = Integer.parseInt(br.readLine()); // 8
        String s2 = br.readLine(); //"10 9 -5 2 3 4 5 -10"

        StringTokenizer st1 = new StringTokenizer(s1);
        StringTokenizer st2 = new StringTokenizer(s2);

        int[] arr = new int[N];
        for(int i=0; i<N; i++) {
            arr[i] = Integer.parseInt(st1.nextToken());
        }
        Arrays.sort(arr);
        while(M-->0) {
            sb.append(count(arr, Integer.parseInt(st2.nextToken()))).append(' ');
        }

        System.out.println(sb);
    }
}