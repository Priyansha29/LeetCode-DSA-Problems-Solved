class Solution {
    public int findNumbers(int[] nums) {
        int count=0;
        for(int i=0;i<nums.length;i++){
            int n = nums[i];
            int d=0;
            while(nums[i]>0){
                nums[i]/=10;
                d++;
            }
        if(d%2==0){
            count++;
        }

        }
        return count;

        
    }
}