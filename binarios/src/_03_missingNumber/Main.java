package _03_missingNumber;

public class Main {
    public static void main(String[] args) {

        int[] nums = {0,1,3,4};
        System.out.println(retorna(nums));
    }
    public static int retorna(int[] nums){
        int x = 0;

        for (int num : nums) {
            x ^= num;
        }

        for (int i = 0; i <= nums.length; i++) {
            x ^= i;
        }

        return x;
    }
}
