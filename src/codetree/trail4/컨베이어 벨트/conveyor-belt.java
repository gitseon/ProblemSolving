import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int T = Integer.parseInt(st.nextToken());

        // 입력
        int[] top = new int[N];
        int[] bottom = new int[N];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; i++) {
            top[i] = Integer.parseInt(st.nextToken());
        }
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; i++) {
            bottom[i] = Integer.parseInt(st.nextToken());
        }
        
        // T초 뒤 벨트의 모습은 T % 2N 만큼 시계방향으로 이동시킨 것과 동일
        int count = T % (2*N);
        for (int i = 0; i < count; i++) {
            int tempT = top[N - 1];
            int tempB = bottom[N - 1];
            // Shift
            for (int j = N - 1; j > 0; j--) {
                top[j] = top[j - 1];
                bottom[j] = bottom[j - 1]; // 1 5 6으로 입력하는 게 아닌 6 5 1로 주기 때문에 역방향으로 움직여야함
            }
            top[0] = tempB;
            bottom[0] = tempT;
        }

        // 벨트 상태 출력
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < N; i++) {
            sb.append(top[i]).append(' ');
        }
        sb.append('\n');
        for (int i = 0; i < N; i++) {
            sb.append(bottom[i]).append(' ');
        }

        System.out.print(sb);
    }
}