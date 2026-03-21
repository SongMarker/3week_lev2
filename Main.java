import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.StringTokenizer;
import java.util.Arrays;

public class Main {
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
       
        // 1. 개수 입력받기
        System.out.print("입력할 정수의 개수를 입력하세요: ");
        String line1 = br.readLine();
        if (line1 == null || line1.isEmpty()) return; // 방어 코드
        
        int n = Integer.parseInt(line1.trim());
    
        // 2. 배열 생성
        int[] arr = new int[n];
        
        // 3. 정수들 입력받기
        System.out.println(n + "개의 정수를 공백으로 구분하여 입력하세요:");
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        for (int i = 0; i < n; i++) {
            if (st.hasMoreTokens()) {
                arr[i] = Integer.parseInt(st.nextToken());
            }
        }
        
        // 4. 결과 출력 (입력 확인용)
        System.out.println("입력된 배열: " + Arrays.toString(arr));

        // 5. Solution 클래스 활용하기
        Solution sol = new Solution();
        String result = sol.solution(arr);
        System.out.println("솔루션 결과: " + result);
    }
}
class Solution {
    public String solution(int[] numbers) {
        return "계산 완료(배열 크기: " + numbers.length + ")";
    }
}