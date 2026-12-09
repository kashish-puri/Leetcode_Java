class Solution {
    public int jump(int[] nums) {
        int far = 0;
        int l = 0, r = 0;
        int jump = 0;
        int n = nums.length;
        while(r < n - 1){
            for(int i = l; i <= r; i++){
                far = Math.max(far, i + nums[i]);
            }
            l = r + 1;
            r = far;
            jump += 1;
        }
        return jump;
    }
}