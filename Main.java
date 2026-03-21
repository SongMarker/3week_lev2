import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.StringTokenizer;
import java.util.Arrays;
import java.util.Comparator;

public class Main {
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
       
        System.out.print("입력할 정수의 개수: ");
        int n = Integer.parseInt(br.readLine());
    
        int[] arr = new int[n];
        
        System.out.println(n + "개의 정수를 공백으로 구분하여 입력하세요:");
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }
        
        // Solution 객체 생성 및 결과 출력
        Solution sol = new Solution();
        System.out.println("가장 큰 수: " + sol.solution(arr));
    }
}

class Solution {
    public String solution(int[] numbers) {
        // 1. int 배열을 String 배열로 변환 (정렬을 위해)
        String[] strNums = new String[numbers.length];
        for (int i = 0; i < numbers.length; i++) {
            strNums[i] = String.valueOf(numbers[i]);
        }

        // 2. 비교 규칙 정의: (o2+o1).compareTo(o1+o2) -> 내림차순 정렬
        // 두 문자열을 합쳤을 때 더 큰 숫자가 되는 순서로 정렬합니다.
        Arrays.sort(strNums, new Comparator<String>() {
            @Override
            public int compare(String o1, String o2) {
                return (o2 + o1).compareTo(o1 + o2);
            }
        });

        // 3. 모든 숫자가 0인 경우 처리 (예: [0, 0, 0] -> "000"이 아닌 "0"이 나와야 함)
        if (strNums[0].equals("0")) {
            return "0";
        }

        // 4. 정렬된 문자열을 하나로 합치기
        StringBuilder answer = new StringBuilder();
        for (String s : strNums) {
            answer.append(s);
        }

        return answer.toString();
    }
}