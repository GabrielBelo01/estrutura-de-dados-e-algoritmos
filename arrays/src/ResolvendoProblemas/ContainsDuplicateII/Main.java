package ResolvendoProblemas.ContainsDuplicateII;


import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {

        int[] nums = {1,2,3,1,2,3};
        System.out.println(contemDuplicadosEmUmEspaco(nums, 3));
    }

    public static boolean contemDuplicadosEmUmEspaco(int[] nums, int k){

        Map<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i < nums.length; i++){
            if(!map.containsKey(nums[i])){
                map.put(nums[i], i);
            }
            else {
                int dif = i - map.get(nums[i]);
                if(dif <= k){
                    return true;
                }
                else{
                    map.put(nums[i],i);
                }
            }
        }

        return false;
    }


}
