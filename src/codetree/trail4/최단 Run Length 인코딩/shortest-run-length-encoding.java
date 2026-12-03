import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        String A = br.readLine().trim();
        
        int N = A.length();
        int answer = 21;

        // 원본의 각 위치를 회전한 문자열의 첫 글자로 선택하기
        for (int start = 0; start < N; start++) {
            char temp = A.charAt(start);
            int count = 1;
            int length = 0;

            // 첫 글자는 이미 셌으므로 두 번째 글자부터 한 바퀴 읽기
            for (int offset = 1; offset < N; offset++) {
                char current = A.charAt((start + offset) % N);

                if (current == temp) {
                    count++;
                } else {
                    // 문자가 바뀌는 순간 끝난 구간의 압축 길이 더하기
                    length += (count == 10 ? 3 : 2);
                    temp = current;
                    count = 1;
                }
            }

            // 마지막 구간은 반복이 끝난 뒤 한 번 더 반영하기
            length += (count == 10 ? 3 : 2);
            answer = Math.min(answer, length);
        }

        System.out.print(answer);
    }
}