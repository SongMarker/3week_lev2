import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.StringTokenizer;
import java.util.Arrays; // 배열 출력을 위해 추가

public class Main {
    
    public static void main(String[] args) throws IOException {
        // 한 줄 입력 객체 생성
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
       
        // n(개수) 입력받기
        System.out.print("입력할 정수의 개수: ");
        int n = Integer.parseInt(br.readLine());
    
        // 크기n인 배열 생성
        int[] arr = new int[n];
        
        // n개 만큼 숫자 입력받기
        System.out.println(n + "개의 정수를 공백으로 구분하여 입력하세요:");

          // 공백을 구분하여 토큰 저장 객체 생성
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            // 토큰을 하나씩 꺼내 정수로 변환 후 배열에 저장
            arr[i] = Integer.parseInt(st.nextToken());
        }
        
        // 결과 출력
        System.out.println("입력된 배열: " + arr);
    }
}