class Solution {
    static class Pair{
        int val;
        int idx;
        Pair(int v, int i){
            this.val = v;
            this.idx = i;
        }
    }
    public int[] twoSum(int[] nums, int target) {
        Pair[] arr = new Pair[nums.length];
        for(int i = 0; i<nums.length; i++) arr[i] = new Pair(nums[i],i);
        Arrays.sort(arr,(a,b) -> a.val-b.val);
        int l = 0;
        int r = nums.length -1;
        while(l<r){
            if(target == arr[l].val + arr[r].val) return new int[] {arr[l].idx,arr[r].idx};
            else if ( target < arr[l].val + arr[r].val) r--;
            else l++;
        }
        return new int[] {};
    }
}