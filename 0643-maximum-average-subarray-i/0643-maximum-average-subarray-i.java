class Solution {
    public double findMaxAverage(int[] nums, int k) {
        double max = 0;
        double sum = 0;
        int x = 0;

        for(int i = 0 ; i < k ; i++){
            sum += nums[i];
            x++;
        }

        max = sum / k;

        if(nums.length > k){
            for(int i = x ; i < nums.length; i++){
                sum = sum - nums[i - k] + nums[i];

                if(max < sum/k){
                    max = sum/k;
                }
            }
        }

        return max;
    }
}