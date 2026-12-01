import java.io.*;

class Main { 
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int k = Integer.parseInt(br.readLine());
        int[] arr = new int[k];
        int result = 0, index = 0; //result 결과
        for(int i=0; i<k; i++) {
            int n = Integer.parseInt(br.readLine());
            if(n!=0) {
                arr[index] = n;
                index++;
            } else {
                index--;
                arr[index] = 0;
            }
        }
        
        for(int i=0; i<index; i++) {
            result += arr[i];
        }
        System.out.println(result);
    }
}
