class Solution {
    public boolean hasDuplicate(int[] nums) {

        HashSet<Integer> set = new HashSet<>();
        boolean duplicate = false;

        for (int num : nums) {

            if (!set.add(num)) {

                duplicate = true;
                break;
            }
        }
        
        return duplicate;
    }
}