package ResolvendoProblemas.ContemDuplicados;

import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {

        int[] nums = {1,2,3,4,5,6,1};

        System.out.println(contemDuplicados(nums));

    }

    public static boolean contemDuplicados(int[] nums){

        Set<Integer> set = new HashSet<>();
        for(int i = 0; i < nums.length; i++){

            if(set.contains(nums[i])){
                return true;
            }

            set.add(nums[i]);
        }
        return false;
    }


}
