package twentysix.d2;

import twentytwo.helper.DailyTask;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Two implements DailyTask {

    public static void main(String[] args) {
        Two day = new Two();
        day.run();
    }

    public String taskA(List<String> input){
        char[] waypoints = "roygbv".toCharArray();

        String searchTerm = input.getFirst();
        int searchIndex = 0;
        int i = 1;


        while(true){
            if(waypoints[i % 6] == searchTerm.charAt(searchIndex)) {
                searchIndex++;
            }
            if(searchIndex == searchTerm.length()){
                return String.valueOf(i);
            }
            i++;
        }
    }

    public String taskB(List<String> input){
        char[] waypoints = "rvbgyo".toCharArray();

        String searchTerm = "";
        final Map<String, Integer> map = new HashMap<>();
        for(char character : input.getFirst().toCharArray()){
            map.merge(String.valueOf(character), 1, Integer::sum);
        }

        for(char wp : waypoints){
            Integer count = map.getOrDefault(String.valueOf(wp), 0);
            for(int j = 0; j < count; j++) {
                searchTerm += wp;
            }
        }
        return taskA(List.of(searchTerm));
    }
}
