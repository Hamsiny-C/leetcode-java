class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
          int half=target-nums[i];
          if(map.containsKey(half)){
            int a=map.get(half);
            int b=i;
            int[] sum={a,b};
            return sum;
          }
          map.put(nums[i],i);
        }
        return new int[]{};
       
        }
    }
