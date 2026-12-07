class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
           
            if(map.containsKey(nums[i])){
                int d=map.get(nums[i]);
                int sub=Math.abs(d-i);
                if(sub<=k){
                    return true;
                }

            }
            map.put(nums[i],i);
        }
        return false;
    }
}