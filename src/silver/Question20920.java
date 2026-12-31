import java.util.*;
import java.io.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        HashMap<String, Integer> map = new HashMap<>();

        while(N-->0) {
            String word = br.readLine();
            if(word.length()>=M) {
                map.put(word, map.getOrDefault(word, 0) + 1);
            }
        }

        List<String> words = new ArrayList<>(map.keySet());
        Collections.sort(words, (a, b) ->
        (!map.get(a).equals(map.get(b))?map.get(b) - map.get(a):
        (a.length()!=b.length()?(b.length() - a.length()):a.compareTo(b))));

        StringBuilder sb = new StringBuilder();
        for(String s : words) {
            sb.append(s).append('\n');
        }
        System.out.println(sb);
    }
}