/** Binary Search , TC(logn)|| SC(1) , two time binary seach perform   */

class Solution {
    public int[] searchRange(int[] nums, int target) {

        int left = lowBound(nums , target);     // method 1    
        int right = highBound(nums , target);   // method 2

        return new int[]{left , right};

    }

    // method 2
    private int highBound(int[] nums , int target){
        int index = -1 , left = 0 , right = nums.length - 1;

        while(left <= right){                       
            int mid = left + (right - left) / 2;

            if(nums[mid] == target){       // first occureence of would have right value greater than itself 
                index = mid;
                left = mid + 1;            // look in the right sub-array

            } else if(nums[mid] < target){
                left = mid + 1;

            } else{
                right = mid - 1;

            }

        }

        return index;
        
    }

    // method 1
    private int lowBound(int[] nums , int target){
        int index = -1 , left = 0 , right = nums.length - 1;

        while(left <= right){
            int mid = left + (right - left) / 2 ;

            if(nums[mid] == target){     // first occureence of would have left value smaller than itself 
                index = mid ;
                right = mid - 1;         // look in the left sub-array

            } else if(nums[mid] < target){
                left = mid + 1;

            } else{
                right = mid - 1;

            }

        }

        return index;

    }
}