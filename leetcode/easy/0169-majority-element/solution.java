class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer,Integer> fr=new HashMap<>();
        int max=0, major=0;
        for(int i=0;i<nums.length;i++){
            fr.put(nums[i],fr.getOrDefault(nums[i],0)+1);
            if(max < fr.get(nums[i])){
                max=fr.get(nums[i]);
                major=nums[i];
            }
        }
        return major;
    }
}