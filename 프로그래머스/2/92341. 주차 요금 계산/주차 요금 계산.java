import java.util.*;

class Solution {
    public int[] solution(int[] fees, String[] records) {

        // 차량번호별 입차 시간, 누적 주차 시간
        HashMap<String, Integer> inTimeMap = new HashMap<>();
        HashMap<String, Integer> totalTimeMap = new HashMap<>();

        for (String record : records) {
            String[] recordArr = record.split(" ");

            String[] timeArr = recordArr[0].split(":");
            int currentTime = Integer.parseInt(timeArr[0]) * 60
                            + Integer.parseInt(timeArr[1]);

            String carNum = recordArr[1];
            String inOut = recordArr[2];

            switch (inOut) {
                case "IN":
                    inTimeMap.put(carNum, currentTime);
                    break;

                case "OUT":
                    // 입차 시간 조회 및 주차 시간 계산
                    int inTime = inTimeMap.get(carNum);
                    int parkingTime = currentTime - inTime;

                    // 누적 주차 시간 저장
                    totalTimeMap.put(carNum,
                        totalTimeMap.getOrDefault(carNum, 0) + parkingTime);

                    inTimeMap.remove(carNum);
                    break;
            }
        }

        // 출차 기록이 없는 차량은 23:59 기준으로 계산
        for (String carNum : inTimeMap.keySet()) {
            int inTime = inTimeMap.get(carNum);
            int parkingTime = (23 * 60 + 59) - inTime;

            totalTimeMap.put(carNum,
                totalTimeMap.getOrDefault(carNum, 0) + parkingTime);
        }

        // 차량번호 오름차순 정렬
        List<String> carNumbers = new ArrayList<>(totalTimeMap.keySet());
        Collections.sort(carNumbers);

        int[] answer = new int[totalTimeMap.size()];

        int index = 0;
        for (String carNum : carNumbers) {

            // 기본요금
            int totalFee = fees[1];

            int totalTime = totalTimeMap.get(carNum);

            // 추가요금
            if (totalTime > fees[0]) {
                totalFee += (int) Math.ceil((double) (totalTime - fees[0]) / fees[2]) * fees[3];
            }

            answer[index++] = totalFee;
        }

        return answer;
    }
}
