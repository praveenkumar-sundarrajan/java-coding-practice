class Solution {
    public int majorityElement(int[] nums) {
    int n = nums.length;
 Map<Integer,Integer> map = new HashMap<>();

 for(int i:nums)
 {
    map.put(i,map.getOrDefault(i,0)+1);
    if(map.get(i)>n/2)
    {
        return i;
    }

 }
 

 return -1;
    }
}
// ✅ Example 1

// Input:

// nums = [3, 2, 3]

// Step:

// 3 → count = 1

// 2 → count = 1

// 3 → count = 2 → (2 > 3/2 = 1) ✅

// Output:

// 3
// ✅ Example 2

// Input:

// nums = [2,2,1,1,1,2,2]

// Step:

// 2 → count = 1

// 2 → count = 2

// 1 → count = 1

// 1 → count = 2

// 1 → count = 3

// 2 → count = 3

// 2 → count = 4 → (4 > 7/2 = 3) ✅

// Output:
// 2