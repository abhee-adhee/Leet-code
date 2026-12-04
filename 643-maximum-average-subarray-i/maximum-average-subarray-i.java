class Solution {
    public double findMaxAverage(int[] nums, int k) {
        double max = 0;
        double sum = 0;
        double avg =0;
        for (int i=0;i<k;i++){
            sum = sum + nums[i];
            
        }
        max = sum/k;
        for(int i=k;i<nums.length;i++){
            sum += nums[i] - nums[i - k];
            avg = sum /k;
            max = Math.max(max , avg);
        }
        
        
        return max;

    }
}