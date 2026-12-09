class Solution {
    public int[] searchRange(int[] nums, int target) {

        int left = lowBound(nums , target);
        int right = highBound(nums , target);

        return new int[]{left , right};

    }

    private int highBound(int[] nums , int target){
        int index = -1 , left = 0 , right = nums.length - 1;

        while(left <= right){
            int mid = left + (right - left) / 2;

            if(nums[mid] == target){
                index = mid;
                left = mid + 1;

            } else if(nums[mid] < target){
                left = mid + 1;

            } else{
                right = mid - 1;

            }

        }

        return index;
        
    }

    private int lowBound(int[] nums , int target){
        int index = -1 , left = 0 , right = nums.length - 1;

        while(left <= right){
            int mid = left + (right - left) / 2 ;

            if(nums[mid] == target){
                index = mid ;
                right = mid - 1;

            } else if(nums[mid] < target){
                left = mid + 1;

            } else{
                right = mid - 1;

            }

        }

        return index;

    }
}