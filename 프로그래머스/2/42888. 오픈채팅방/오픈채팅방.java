import java.util.*;

class Solution {
    public String[] solution(String[] record) {
        
        // uid, name
        HashMap<String, String> userMap = new HashMap<>();
        
        // 입출 문자열 저장
        ArrayList<String[]> list = new ArrayList<>();
        
        for(String rec : record) {
            String[] input = rec.split(" ");   
            
            String op = input[0];
            String uid = input[1];
            
            if(!op.equals("Leave")) {
                String name = input[2];
                
                userMap.put(uid, name);
            }
            
            list.add(new String[]{uid, op});
        }
        
        ArrayList<String> temp = new ArrayList<>();
        
        for (String[] l : list) {
            String name = userMap.get(l[0]);
            String op = l[1];
            
            switch(op) {
                case "Enter":
                    temp.add(name + "님이 들어왔습니다.");
                    break;
                case "Leave":
                    temp.add(name + "님이 나갔습니다.");
                    break;
            }
        }
        
        String[] answer = new String[temp.size()];
        int i = 0;
        for(String t : temp) {
            answer[i++] = t;
        }
        
        return answer;
    }
}