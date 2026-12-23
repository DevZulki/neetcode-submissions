class Solution {
    public int findDuplicate(int[] nums) {
        // treat nums as a linked list: index i points to nums[i]
        int slow = nums[0];
        int fast = nums[0];

        // phase 1: find a meeting point inside the cycle
        do {
            slow = nums[slow];
            fast = nums[nums[fast]];
        } while (slow != fast);

        // phase 2: find the cycle entrance, which is the duplicate
        slow = nums[0];
        while (slow != fast) {
            slow = nums[slow];
            fast = nums[fast];
        }

        return slow;
    }
}