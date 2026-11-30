class Solution {
    public int threeSumClosest(int[] nums, int target) {
        Arrays.sort(nums);
        int closet = nums[0]+ nums[1] + nums[2];

        for(int i =0;i< nums.length-2;i++){
            int first = nums[i];
            int l = i+1;
            int r = nums.length-1;
            
            while(l < r){
                int sum = first + nums[l] + nums[r];
                if(Math.abs(sum - target) < Math.abs(closet - target)){
                    closet = sum;
                }

                if(sum == target){
                    return sum;
                }else if(sum > target){
                    r--;
                }
                else{
                    l++;;
                }
            }
        }
        return closet;
    }
}




