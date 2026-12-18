class Solution {
    public ArrayList<Integer> twoSum(int[] lst, int target)
    {
        int i = 0;
        int j = lst.length - 1;

        while (i != j)
        {
            int sum = lst[i] + lst[j];
            if(sum == target)
            {   
                return new ArrayList<>(Arrays.asList(lst[i], lst[j]));
            }
            else if (sum > target)
            {
                j--;
            }
            else if (sum < target)
            {
                i++;
            }
        }
        return null;
    }
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        int i = 0;
        List<List<Integer>> threeSums = new ArrayList<>();
        while(i < nums.length - 2)
        {
            ArrayList<Integer> threeSum = new ArrayList<>();
            threeSum.add(nums[i]);
            System.out.println(nums[i]);
            ArrayList<Integer> twoSum = this.twoSum(Arrays.copyOfRange(nums, i+1, nums.length), -nums[i]);
            System.out.println(twoSum);

            if(twoSum != null)
            {
                threeSum.addAll(twoSum);
                threeSums.add(threeSum);
            }
            
            int temp = nums[i];
            i++;
            while(i<nums.length && nums[i] == temp)
            {
                i++;
            }
        }
        return threeSums;
    }
}
