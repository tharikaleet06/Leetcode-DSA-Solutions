class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        HashMap<Integer,Integer>map=new HashMap<>();
        int sum=0;
        for(int i=0;i<k;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
            if(map.get(nums[i])==1){
                sum+=nums[i];
            }
        }
        int max=0;
        if(map.size()==k){
            max=sum;
        }
        for(int j=k;j<nums.length;j++){
            map.put(nums[j],map.getOrDefault(nums[j],0)+1);
            if(map.get(nums[j])==1){
                sum+=nums[j];
            }
            if(map.get(nums[j-k])==1){
                sum-=nums[j-k];
            }
            map.put(nums[j-k],map.get(nums[j-k])-1);
            if(map.get(nums[j-k])==0){
                map.remove(nums[j-k]);
            }
            if(map.size()==k){
                max=Math.max(max,sum);
            }
        }
        return max;
    }
}
