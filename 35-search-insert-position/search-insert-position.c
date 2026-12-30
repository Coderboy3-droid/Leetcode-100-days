int searchInsert(int* nums, int n, int target) {
    int low = 0;
    int high = n-1;
    int mid = 0;
    while(low <=high){
        mid = low + (high-low)/2;
        if(nums[mid]==target){
            return mid;

        }
        else if(nums[mid] > target){
            high = mid-1;
        }
        else {
            low = mid + 1;
        }
    }
    if(low > high){
        for(int i=0; i<n; i++){
            if(nums[i] > target){
                return i;
            }
        }

    }
    return n;
}