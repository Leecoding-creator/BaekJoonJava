import java.io.*;
import java.util.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        
        while(true) {
            String s = br.readLine();
            boolean b = true;
            if(s.equals(".")) { //온점
                break;
            } 
            Deque<Character> stack = new ArrayDeque<>();
            for(char c : s.toCharArray()) {
                if(c=='.') { // 마침표
                    break;
                } 
                if(c == '(' || c == '[') {
                    stack.push(c);
                    continue;
                } else if(c == ')' || c == ']') {
                    if(stack.isEmpty()) { //스택이 비어있음
                        b = false;
                        break;
                    } else { //스택이 비어있지 않음
                        if(c == ')'&&stack.peek()=='(') {
                            stack.pop();
                        } else if(c == ']'&&stack.peek()=='[') {
                            stack.pop();
                        } else { // ex "(]"
                            b = false;
                            break;
                        }
                   }
                }
                
            }
            if(!b) { break; }
            sb.append((stack.isEmpty()&&b)?"yes":"no").append('\n');
        }
        System.out.print(sb);
    }
}