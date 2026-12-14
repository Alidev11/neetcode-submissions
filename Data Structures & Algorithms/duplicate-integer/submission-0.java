class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> set = new HashSet<>();

        for(int nb : nums){
            if(!set.add(nb))    return true;
        }

        return false;
    }
}