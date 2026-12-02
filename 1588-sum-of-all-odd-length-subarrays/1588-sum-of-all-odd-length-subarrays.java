class Solution {
    public int sumOddLengthSubarrays(int[] arr) {
        int ans=0;
        for(int i=1;i<arr.length;i++){
            arr[i]= arr[i]+arr[i-1];
        }
        for(int st=0;st<arr.length;st++){
            for(int ed=st;ed<arr.length;ed++){
                int len = ed- st+1;
                if(len % 2 !=0){
                    int sum=arr[ed]-(st==0?0:arr[st-1]);
                    ans+=sum;
                }
                
            }
        }

      return ans;  
    }
}