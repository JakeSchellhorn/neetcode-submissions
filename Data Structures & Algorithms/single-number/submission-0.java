class Solution {
    public int singleNumber(int[] nums) {
        HashSet<Integer> numset = new HashSet();

        for (int n : nums) {
            if (numset.contains(n)) {
                numset.remove(n);
            } else {
                numset.add(n);
            }
        }
        return numset.iterator().next();
    }
}
