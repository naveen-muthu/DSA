class Solution {
    public int majorityElement(int[] arr) {
        Arrays.sort(arr);
        int num=0,great=arr[0],max=0;
        for(int i=1;i<arr.length;i++){
            if(arr[i]==arr[i-1]){
                num++;
            }
            else{
                num=1;
            }
            if(num>max){
                great=arr[i];
                max=num;
            }

        }
        return great;
    }
}