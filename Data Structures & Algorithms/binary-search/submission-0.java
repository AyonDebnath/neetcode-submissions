class Solution {
    public int search(int[] nums, int target) {
        int start = 0;
        int end = nums.length - 1 ;
        int middle = (start+end)/(int)2;
        
        while(start <= end)
        {
            if(nums[middle] == target)
            {
                return middle;
            }
            else if (nums[middle] > target){
                end = middle - 1;
                middle = (start+end)/(int)2;
            }
            else if (nums[middle] < target)
            {
                start = middle + 1;
                middle = (start+end)/(int)2;
            }
        }
        return -1;
    }
}
