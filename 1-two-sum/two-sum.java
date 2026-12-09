class Solution {
    public int[] twoSum(int[] nums, int target) {
  HashMap<Integer,Integer> map=new HashMap<>();
  for(int i=0;i<nums.length;i++){
    map.put(nums[i],i);}
    for(int i=0;i<nums.length;i++){
    int sol=target-nums[i];
    if(map.containsKey(sol)&& map.get(sol)!=i){
        return new int[]{i,map.get(sol)};
    }
  }       
return new int[]{};
    }
}