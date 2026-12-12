class Solution {
    public long maxProduct(int[] nums) {
        long arr[]=new long[nums.length];
        for(int i=0;i<nums.length;i++){
            if(nums[i]>=0){
                arr[i]=nums[i];
            }
            else{
                arr[i]=nums[i]*-1;
            }
        }
        Arrays.sort(arr);
        long ans=arr[arr.length-1]*arr[arr.length-2]*100000;
        return ans;
        
    }
}