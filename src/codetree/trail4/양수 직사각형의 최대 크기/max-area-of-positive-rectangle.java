import java.util.*;
import java.io.*;

public class Main {

    static int[][] grid;
    static int N;
    static int M;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());

        grid = new int[N][M];
        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < M; j++) {
                grid[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        // 모든 값이 양수인 최대 크기의 직사각형 찾기
        // 행을 음수 만날 때까지 늘리고 음수 만나면 너비만큼 아래로 내려가 너비만큼 탐색
        // 크기를 기록해서 그 곱을 최댓값으로 갱신
        // 완전 탐색 베이스에 해당 칸 시작이 음수면 패스
        // n, m 크기가 20까지라 제한시간 1초안에 완전탐색 가능

        // int row = 0; // 행 길이
        // int col = 0; // 열 길이
        int size = 0;
        int answer = -1; // 양수 직사각형의 최대 크기
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                if (grid[i][j] <= 0) continue;
                size = rect(i, j);
                if (answer < size) answer = size;
            }
        } // for i end

        System.out.print(answer);
    }

    // 주어진 좌표로부터 조건을 만족하는 직사각형 크기 반환
    static int rect(int x, int y) {
        int row = 0;
        int col = 0;
        int size = 1;
        // 최대 row에서 col 각각 계산하여 size 최대로 반환
        for (int j = y; j < M; j++) {
            if (grid[x][j] > 0) {
                row++;
                col = 0;
                boolean flag = true;
                for (int i = x; i < N; i++) {
                    for (int k = y; k <= j; k++) {
                        if (grid[i][k] <= 0) {
                            flag = false;
                            break;
                        }
                    }
                    if (!flag) break;
                    col++;
                }
            } else {
               break;
            }
            int temp = row * col;
            if (size < temp) size = temp;
        }
        
        return size;
    }
}
