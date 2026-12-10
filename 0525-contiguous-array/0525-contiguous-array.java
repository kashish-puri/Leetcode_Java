class Solution {
    public int findMaxLength(int[] nums) {
        HashMap<Integer, Integer> mp = new HashMap<>();
        mp.put(0, -1);
        int sum = 0;
        int maxlen = 0;
        for(int i = 0; i < nums.length; i++){
            if(nums[i] == 0) sum -= 1;
            else if(nums[i] == 1) sum += 1;
            if(mp.containsKey(sum)){
                int idx = mp.get(sum);
                int len = i - idx;
                maxlen = Math.max(maxlen, len);
            }
            else{
                mp.put(sum , i);
            }
        } 
        return maxlen;
    }
}