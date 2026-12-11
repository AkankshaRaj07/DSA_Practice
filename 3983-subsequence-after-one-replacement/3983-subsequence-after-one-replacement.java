class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length(), m = t.length();
        if(n>m) return false;
        int[] l = new int[n], r = new int[n];
        int j = 0; 
        for(int i = 0; i<n; i++){
            while(j<m && s.charAt(i)!=t.charAt(j))j++;
            l[i] = j==m?-1:j++;
        }
        if(l[n-1]!=-1) return true; 
        j= m-1;
        for(int i = n-1; i>=0; i--){
            while(j>=0 && s.charAt(i)!= t.charAt(j)) j--;
            r[i] = j<0 ?-1: j--;
        }
        for(int i = 0; i<n; i++){
            int L = i==0 ? -1: l[i-1];
            int R = i == n-1?m:r[i+1];
            if((i==0 || L!=-1) && (i==n-1 || R!=-1) && L+1<R) return true;
        }
        return false;
    }
}