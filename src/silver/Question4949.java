import java.io.*;
import java.util.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        while(true) {
            String s = br.readLine();
            if (s.equals(".")) {
                break;
            }
            Deque<Character> stack = new ArrayDeque<>();
            boolean b = true;
            for(char c : s.toCharArray()) {
                if(c=='('||c=='[') { //if c 가 소괄호 혹은 대괄호로 시작
                    stack.push(c);
                }  else if(c=='.') { //if c가 마침표
                    break;
                } else if (c==')'||c==']') { //if c 가 소괄호 혹은 대괄호로 닫힘
                    if(stack.isEmpty()) { //stack NULL
                        b = false;
                        break;
                    } else { //stack notNULL
                        if (c==')'&&stack.peek()=='(') {
                            stack.pop();
                        } else if (c==']'&&stack.peek()=='[') {
                            stack.pop();
                        } else { //짝이 맞지 않은 경우 ex) "(]"
                            b = false;
                            break;
                        }
                    }
                }if(!b) {
                    break;
                }
            }
            System.out.println((stack.isEmpty()&&b)?"yes":"no");
        }
    }
}