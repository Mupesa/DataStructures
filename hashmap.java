import java.util.HashMap;
import java.util.Arrays;

class Solution {

    public int[] twoSum(int[] nums, int target) {

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];

            if (map.containsKey(complement)) {
                return new int[] { map.get(complement), i };
            }

            map.put(nums[i], i);
        }

        return new int[0];
    }

    public static void main(String[] args) {

        Solution sol = new Solution();

        int[] nums = {2, 7, 11, 15};
        int target = 9;

        int[] result = sol.twoSum(nums, target);

        System.out.println(Arrays.toString(result));
    }
}

/*
nums = [2, 7, 11, 15]
target = 9

i = 0 → num = 2 → complement = 7 → not found → store (2,0)
i = 1 → num = 7 → complement = 2 → FOUND → return [0,1]

⏱ Complexity Analysis

Time: O(n)
(Single pass, HashMap operations are O(1) average)

Space: O(n)
(HashMap storage)
 */
