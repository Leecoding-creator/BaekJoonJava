import java.io.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int T = Integer.parseInt(br.readLine());
        while(T-->0) {
            int count = 0;
            String s = br.readLine();
            for(char c : s.toCharArray()) {
                if(c=='(') {
                    count++;
                } else {
                    count--;
                }
                if(count == -1) {
                    break;
                }
            }
            System.out.println((count==0)?"YES":"NO");
        }
    }
}