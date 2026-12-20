class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        int i = 0;
        List<List<Integer>> result = new ArrayList<>();
        while (i < nums.length)
        {
            int j = i+1;
            int k = nums.length-1;
            while(j<nums.length && j<k)
            {
                int threeSum = nums[i] + nums[j] + nums[k];
                if(threeSum > 0)
                {
                    k--;
                }
                else if(threeSum < 0)
                {
                    j++;
                }
                else if (threeSum == 0)
                {
                    List<Integer> temp = new ArrayList<>();
                    temp.add(nums[i]);
                    temp.add(nums[j]);
                    temp.add(nums[k]);
                    result.add(temp);
                
                    j++;
                    while(j < nums.length && nums[j-1] == nums[j])
                    {
                        j++;
                    }
                }
            }
            i++;
            while(i < nums.length && nums[i-1] == nums[i])
            {
                i++;
            }
        }
        return result;
    }
}
