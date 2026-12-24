import java.util.*;
import java.io.*;

public class Main {
    static Map<String, Integer> map = new HashMap<>();
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        map.put("black", 0);
        map.put("brown", 1);
        map.put("red", 2);
        map.put("orange", 3);
        map.put("yellow", 4);
        map.put("green", 5);
        map.put("blue", 6);
        map.put("violet", 7);
        map.put("grey", 8);
        map.put("white", 9);

        long x = map.get(br.readLine()) * 10;
        x += map.get(br.readLine());
        x *= Math.pow(10, map.get(br.readLine()));

        System.out.print(x);
    }
}