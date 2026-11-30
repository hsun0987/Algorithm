import java.util.*;

class Solution {
    public int[] solution(int[] fees, String[] records) {

        // 입출차 확인 스택
        Stack<String[]> stack1 = new Stack<>();
        Stack<String[]> stack2 = new Stack<>();
        
        // 차량번호, 주차요금
        HashMap<String, Integer> map = new HashMap<>();
        
        for(String str : records) {
            String[] now = str.split(" ");
            
            String input = now[2];
            
            switch(input) {
                case "IN":
                    stack1.push(now);
                    break;
                case "OUT":
                    while(!stack1.isEmpty()) {
                        String s[] = stack1.pop();
                        
                        // 차량번호가 같은 것 출차 후 요금 계산
                        if(now[1].equals(s[1])) {
                            String[] a = s[0].split(":");
                            String[] b = now[0].split(":");
                            
                            int inTime = Integer.valueOf(a[0]) * 60 + Integer.valueOf(a[1]);
                            int outTime = Integer.valueOf(b[0]) * 60 + Integer.valueOf(b[1]);
                            // 누적 주차시간 계산
                            int sumTime = outTime - inTime;
                            
                            map.put(now[1], map.getOrDefault(now[1], 0) + sumTime);
                            
                            // 다시 stack2 -> stack1
                            while(!stack2.isEmpty()) {
                                stack1.push(stack2.pop());
                            }
                            
                            break;
                        }else {
                            stack2.push(s);
                        }
                    }
            }
        }
        
        // 입차만 있는 경우 23:59 로 계산
        while(!stack1.isEmpty()) {
            String[] now = stack1.pop();
            String[] a = now[0].split(":");
            int[] b = new int[]{23, 59};
            
            int inTime = Integer.valueOf(a[0]) * 60 + Integer.valueOf(a[1]);
            int outTime = b[0] * 60 + b[1];
            // 누적 주차시간 계산
            int sumTime = outTime - inTime;

            map.put(now[1], map.getOrDefault(now[1], 0) + sumTime);
        }
        
        // map 키 순 정렬 후 answer에 넣기
        List<String> keys = new ArrayList<>(map.keySet());
        Collections.sort(keys);

        int[] answer = new int[map.size()];
        
        int i = 0;
        for(String key : keys) {
            
            // 주차요금 계산
            int sumFee = fees[1]; // 기본요금

            double sumTime = map.get(key);
            // 추가요금
            if(sumTime > fees[0]) {
                sumFee += (int) Math.ceil((sumTime - fees[0]) / fees[2]) * fees[3];
            }
            
            answer[i] = sumFee;
            i++;
        }
        
        return answer;
    }
}