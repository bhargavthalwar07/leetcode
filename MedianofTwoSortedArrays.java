/**
 * LeetCode #4: Median of Two Sorted Arrays
 * 
 * Problem: Given two sorted arrays, find the median of the combined sorted array.
 * Time Complexity: O(log(min(m,n))) - Binary search on smaller array
 * Space Complexity: O(1) - No extra space used
 * 
 * ============== REAL-TIME EXAMPLES ==============
 * 
 * 1. MERGING COMPANY SALARY DATA:
 *    - Company A has sorted salaries: [30K, 50K, 70K]
 *    - Company B has sorted salaries: [40K, 60K, 80K, 100K]
 *    - HR needs median salary for the merged company quickly
 * 
 * 2. SENSOR DATA FUSION (IoT):
 *    - Temperature sensor 1 readings: [20.1, 21.5, 22.3]
 *    - Temperature sensor 2 readings: [20.8, 21.2, 22.0, 22.5]
 *    - Find median temperature without storing all data
 * 
 * 3. STOCK PRICE ANALYSIS:
 *    - Morning prices: [100, 102, 105]
 *    - Afternoon prices: [101, 103, 106, 108]
 *    - Find median price for the entire day
 * 
 * 4. DATABASE QUERY OPTIMIZATION:
 *    - Two sorted result sets from different database shards
 *    - Find median without fully merging large datasets
 * 
 * 5. LOAD BALANCER METRICS:
 *    - Server cluster A response times: [10ms, 15ms, 20ms]
 *    - Server cluster B response times: [12ms, 18ms, 25ms]
 *    - Determine overall median response time
 */
class Solution {
    
    /**
     * Binary Search approach to find median
     * 
     * KEY INSIGHT:
     * - Median divides the combined array into two equal halves
     * - Left half has (m+n+1)/2 elements
     * - We partition both arrays such that:
     *   * All elements in left partitions <= All elements in right partitions
     * 
     * VISUAL REPRESENTATION:
     * 
     * nums1:  [1, 3, | 5, 7]       partitionX = 2
     *              ↑
     * nums2:  [2, | 4, 6, 8]       partitionY = 1
     *            ↑
     * 
     * Left partition: {1, 3, 2}    Right partition: {5, 7, 4, 6, 8}
     * 
     * For valid partition: maxLeft <= minRight
     */
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        // STEP 1: Always binary search on smaller array for O(log(min(m,n)))
        if (nums1.length > nums2.length) {
            return findMedianSortedArrays(nums2, nums1);
        }
        
        int m = nums1.length;
        int n = nums2.length;
        int low = 0, high = m;
        
        // STEP 2: Binary search for correct partition
        while (low <= high) {
            // Partition point in nums1
            int partitionX = (low + high) / 2;
            
            // Partition point in nums2 (ensures left half has correct size)
            // (m + n + 1) / 2 ensures odd-length median is in left half
            int partitionY = (m + n + 1) / 2 - partitionX;
            
            // STEP 3: Get boundary elements
            // Use MIN_VALUE/MAX_VALUE for edge cases (empty partition)
            
            // Largest element on left side of nums1's partition
            int maxLeftX = (partitionX == 0) ? Integer.MIN_VALUE : nums1[partitionX - 1];
            
            // Smallest element on right side of nums1's partition
            int minRightX = (partitionX == m) ? Integer.MAX_VALUE : nums1[partitionX];
            
            // Largest element on left side of nums2's partition
            int maxLeftY = (partitionY == 0) ? Integer.MIN_VALUE : nums2[partitionY - 1];
            
            // Smallest element on right side of nums2's partition
            int minRightY = (partitionY == n) ? Integer.MAX_VALUE : nums2[partitionY];
            
            // STEP 4: Check if we found the correct partition
            if (maxLeftX <= minRightY && maxLeftY <= minRightX) {
                // ✅ VALID PARTITION FOUND!
                
                if ((m + n) % 2 == 0) {
                    // Even length: median = average of two middle elements
                    // Max of left partition + Min of right partition
                    return (Math.max(maxLeftX, maxLeftY) + 
                            Math.min(minRightX, minRightY)) / 2.0;
                } else {
                    // Odd length: median = max of left partition
                    return Math.max(maxLeftX, maxLeftY);
                }
            } 
            else if (maxLeftX > minRightY) {
                // maxLeftX is too big, move partition left in nums1
                high = partitionX - 1;
            } 
            else {
                // maxLeftY is too big, move partition right in nums1
                low = partitionX + 1;
            }
        }
        
        // Should never reach here with valid sorted input
        throw new IllegalArgumentException("Input arrays are not sorted!");
    }
    
    // =============== TEST CASES ===============
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // Test Case 1: Odd total length
        int[] nums1 = {1, 3};
        int[] nums2 = {2};
        System.out.println("Test 1: " + solution.findMedianSortedArrays(nums1, nums2));
        // Expected: 2.0 | Merged: [1,2,3] → median = 2
        
        // Test Case 2: Even total length
        int[] nums3 = {1, 2};
        int[] nums4 = {3, 4};
        System.out.println("Test 2: " + solution.findMedianSortedArrays(nums3, nums4));
        // Expected: 2.5 | Merged: [1,2,3,4] → median = (2+3)/2 = 2.5
        
        // Test Case 3: One empty array
        int[] nums5 = {};
        int[] nums6 = {1};
        System.out.println("Test 3: " + solution.findMedianSortedArrays(nums5, nums6));
        // Expected: 1.0
        
        // Test Case 4: Negative numbers
        int[] nums7 = {-5, -3, -1};
        int[] nums8 = {-2, 0, 2, 4};
        System.out.println("Test 4: " + solution.findMedianSortedArrays(nums7, nums8));
        // Expected: -1.0 | Merged: [-5,-3,-2,-1,0,2,4] → median = -1
        
        // Test Case 5: Same elements
        int[] nums9 = {1, 1, 1};
        int[] nums10 = {1, 1, 1};
        System.out.println("Test 5: " + solution.findMedianSortedArrays(nums9, nums10));
        // Expected: 1.0
    }
}