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

        // N과 M이 각각 20 이하이므로 모든 왼쪽 위 좌표와 너비를 시도할 수 있다.
        // 양수 직사각형이 없으면 초기값 -1을 출력한다.
        int size = 0;
        int answer = -1; // 양수 직사각형의 최대 크기
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                // 왼쪽 위 칸이 0 이하라면 이 칸에서 시작하는 후보는 모두 실패한다.
                if (grid[i][j] <= 0) continue;
                size = rect(i, j);
                if (answer < size) answer = size;
            }
        }

        StringBuilder sb = new StringBuilder();
        sb.append(answer).append('\n');
        System.out.print(sb);
    }

    // (x, y)를 왼쪽 위로 고정한 양수 직사각형의 최대 넓이
    static int rect(int x, int y) {
        int row = 0; // 첫 행에서 오른쪽으로 확보한 너비
        int col = 0; // 현재 너비 전체가 양수인 연속 행의 개수
        int size = 1;
        // 오른쪽 끝 j를 한 칸씩 이동하며 각 너비의 최대 높이를 구한다.
        for (int j = y; j < M; j++) {
            if (grid[x][j] > 0) {
                row++;
                col = 0; // 너비가 바뀌면 유효한 높이를 다시 센다.
                boolean flag = true;
                for (int i = x; i < N; i++) {
                    for (int k = y; k <= j; k++) {
                        if (grid[i][k] <= 0) {
                            flag = false;
                            break;
                        }
                    }
                    // 실패한 행은 세지 않는다. 더 내려가도 이 행을 포함하게 된다.
                    if (!flag) break;
                    col++;
                }
            } else {
                // 뒤의 너비 후보도 첫 행의 이 칸을 포함하므로 탐색을 끝낸다.
                break;
            }
            // 이 너비에서 아래로 갈 수 있는 최대 높이로 넓이를 갱신한다.
            int temp = row * col;
            if (size < temp) size = temp;
        }

        return size;
    }
}
