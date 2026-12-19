import java.util.*;
class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        ArrayList<Integer> arr= new ArrayList<>();
        int count = 0;
        for(int i=0;i<nums.length;i++){
           
           
           if(nums[i] == 1){
            count++;
           }else{
            
            count = 0;
           }
           arr.add(count);
        }
        int max = Integer.MIN_VALUE;
        for(int i=0;i<arr.size();i++){
            if(arr.get(i) > max){
                max = arr.get(i);
            }
        }
        return max;
    }
}