
/*
nums = [1, 3, 5, 7, 9, 11]
x = 7

low = 0, high = 5
mid = (0 + 5) / 2 = 2 → nums[2] = 5
7 > 5 → search right

low = 3, high = 5
mid = (3 + 5) / 2 = 4 → nums[4] = 9
7 < 9 → search left

low = 3, high = 3
mid = 3 → nums[3] = 7 ✅ FOUND

⏱ Complexity

Time: O(log n)

Space: O(1)

When to Use Binary Search

Array must be sorted

Large datasets

Fast lookups
*/


public class binarySearch {

    public int BinarySearch(int[] nums, int x) 
    {

        int low=0;
        int high= nums.length-1;
        int mid;

        while(low <= high)
        {
            mid= low + (high - low)/2;   //This is done to avoid overflow risk

            if (nums[mid]== x)
            {
                return mid;
                
            }
            else if(x < nums[mid])
            {
                high= mid-1;
            }
            else
            {
                low=mid+1;
            }
                
            }
            return -1;
        }

        
        
    }

