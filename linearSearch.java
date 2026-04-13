/*nums = [4, 7, 1, 9, 3]
x = 9
Output = 3

Time= O(n), Space= O(1) 
*/


class linearSearch {
    public int Search(int[] nums, int x) {

        for(int i=0; i<nums.length ;i++)
        {
            if(nums[i]==x)
            {
                return i;
            }
        }

        return -1;
        
    }
}
