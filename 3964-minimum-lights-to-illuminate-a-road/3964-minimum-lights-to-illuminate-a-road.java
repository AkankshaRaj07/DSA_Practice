class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n+1];
        for(int i = 0; i<n; i++){
            int v = lights[i];
            if(lights[i]>0){
                int low = Math.max(0, i- v);
                int high = Math.min(n-1,i+v);
                diff[low]++;
                diff[high+1]--;
            }
        }
        int ans = 0, cur = 0, len = 0;
        for(int i =0; i<n; i++){
            cur+=diff[i];
            if(cur==0) len++;
            else {
                ans+=(len+2)/3;
                len = 0;
            }
        }
        ans +=(len+2)/3;
        return ans;
    }

}