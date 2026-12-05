import java.util.*;
import java.io.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        Deque<Integer> stack = new ArrayDeque<>();
        StringBuilder sb = new StringBuilder();
        int n = Integer.parseInt(br.readLine());
        int cur = 1; // push 에 넣은 수
        while(n-->0) {
            int num = Integer.parseInt(br.readLine());
            while(cur<=num) {
                stack.push(cur); //1~n 까지 입력
                sb.append('+').append('\n');
                cur++;
            }
            if(!stack.isEmpty()) { // 스택 내 탐색
                while(true) {
                    if(stack.isEmpty()) { break; } //peek 예외 처리
                    if(stack.peek()==num) { //peek와 탐색 숫자가 같은 경우
                        stack.pop();
                        sb.append('-').append('\n');
                    } else { //peek와 탐색 숫자가 다른 경우
                        break;
                    }
                }
            }
        }
        System.out.println(stack.isEmpty()?sb:"NO");
    }
}