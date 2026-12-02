package twentysix.d1;

import twentytwo.helper.DailyTask;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class One implements DailyTask {

    public static void main(String[] args) {
        One day = new One();
        day.run();
    }

    public String taskA(List<String> input){
        Map<Integer, Integer> map = new HashMap<>();

        for(String line : input){
            int i = map.getOrDefault(Integer.valueOf(line), 0);
            map.put(Integer.valueOf(line), i + 1);
        }

        List<Map.Entry<Integer, Integer>> top3 = map.entrySet()
                .stream()
                .sorted(Map.Entry.<Integer, Integer>comparingByValue().reversed())
                .limit(3)
                .toList();

        long result = top3.stream().map(Map.Entry::getKey).reduce(1, (a, b) -> a * b);

        return String.valueOf(result);
    }

    public String taskB(List<String> input){
        Map<Integer, Integer> map = new HashMap<>();

        for(String line : input){
            int i = map.getOrDefault(Integer.valueOf(line), 0);
            map.put(Integer.valueOf(line), i + 1);
        }

        List<Map.Entry<Integer, Integer>> flow3 = map.entrySet()
                .stream()
                .sorted(Map.Entry.<Integer, Integer>comparingByValue())
                .limit(3)
                .toList();

        long result = flow3.stream().map(Map.Entry::getKey).reduce(1, (a, b) -> a * b);

        return String.valueOf(result);
    }
}
