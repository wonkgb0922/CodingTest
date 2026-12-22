import java.sql.Array;
import java.util.*;
import java.io.*;

public class Main {
    static int n, m;
    static final int INF = 100000;
    static List<Node> list = new ArrayList<>();
    static List<Node> extra = new ArrayList<>();
    static PriorityQueue<Node> pq = new PriorityQueue<>();
    static int[][] ary;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        StringTokenizer st = new StringTokenizer(br.readLine());

        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());

        ary = new int[n][n];
        for(int i = 0; i < n; i++) {
            Arrays.fill(ary[i], INF);
        }

        for(int i = 0; i < n - 1; i++) {
            st = new StringTokenizer(br.readLine());
            for(int j = i + 1; j < n; j++) {
                pq.add(new Node(i, j, Integer.parseInt(st.nextToken())));
            }
        }
        int res = 1;
        while(!pq.isEmpty()) {
            Node top = pq.poll();
            // 뽑은 node가 직접 연결인지, 간접 연결인지 판별
            // 간접 연결이라면, 정합성이 옳은지 검사 필요

//            System.out.println(top.u + " " + top.v + " " + top.w);
            if(ary[top.u][top.v] != INF) {
                if(ary[top.u][top.v] < top.w) {
                    // 연결 불가
                    res = 0;
                    break;
                }
                else if(ary[top.u][top.v] > top.w) {
                    // 직접 연결
                    list.add(new Node(top.u, top.v ,top.w));
                }
                else {
                    extra.add(new Node(top.u, top.v, top.w));
                    continue;
                }
            }
            else {
                // 간접 연결이 없으므로, 직접 연결
                list.add(new Node(top.u, top.v ,top.w));
            }
            
            ary[top.u][top.v] = top.w;
            ary[top.v][top.u] = top.w;

            for(int k = 0; k < n; k++) {
                // 최단거리 연결
                for(int i = 0; i < n; i++) {
                    if(i == k) continue;
                    for(int j = 0; j < n; j++) {
                        if(j == i || j == k) continue;

                        ary[i][j] = Math.min(ary[i][j], ary[i][k] + ary[k][j]);
                    }
                }
            }
        }

        if(list.size() + extra.size() < m || list.size() > m) res = 0;

        if(res == 0)
            sb.append(0);
        else {
            sb.append("1\n");
            for(Node node : list) {
                sb.append(node.u + 1).append(" ").append(node.v + 1).append(" ").append(node.w).append("\n");
            }
            for(int i = 0; i < extra.size(); i++) {
                if(list.size() + i == m) break;
                sb.append(extra.get(i).u + 1).append(" ").append(extra.get(i).v + 1).append(" ").append(extra.get(i).w).append("\n");
            }
        }
        System.out.print(sb);
    }
}

class Node implements Comparable<Node> {
    public Node(int u, int v, int w) {
        this.u = u;
        this.v = v;
        this.w = w;
    }

    @Override
    public int compareTo(Node node) {
        if(this.w == node.w)
            return Integer.compare(this.u, node.u);
        return Integer.compare(this.w, node.w);
    }

    public int u;
    public int v;
    public int w;
}