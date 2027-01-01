class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int count = 0, count1 = 0;
        int element = -1, element1 = -1;
        for(int i = 0; i < nums.length; i++){
            if(count == 0 && nums[i] != element1){
                count++;
                element = nums[i];
            }
            else if(count1 == 0 && nums[i] != element){
                count1++;
                element1 = nums[i];
            }
            else if(nums[i] == element) count++;
            else if(nums[i] == element1) count1++;
            else{
                count--;
                count1--;
            }
        }
        List<Integer> list = new ArrayList<>();
        int c = 0, c1 = 0;
        for(int i = 0; i < nums.length; i++){
            if(nums[i] == element) c++;
            if(nums[i] == element1) c1++;
        }
        if(c > nums.length/3) list.add(element);
        if(c1 > nums.length/3 && element1 != element) list.add(element1);
        return list;
    }
}