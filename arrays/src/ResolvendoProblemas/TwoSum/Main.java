package ResolvendoProblemas.TwoSum;

import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {

        int[] nums = {2,11,15,7};
        int target = 9;


        Map<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i < nums.length; i++){
            int complemento = target - nums[i];

            if(map.containsKey(complemento)){
                System.out.println(map.get(complemento) + " " + i);
            }
            else{
                map.put(nums[i], i);
            }


        }

    }
}
