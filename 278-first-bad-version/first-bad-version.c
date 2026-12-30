// The API isBadVersion is defined for you.
// bool isBadVersion(int version);
#include<stdbool.h>
int firstBadVersion(int n) {
    int low = 0;
    int high = n;
    int min_idx = n;
    int mid = 0;
    int res = 0;
    while(low <= high){
        mid = low + (high - low)/2;
        if(isBadVersion(mid)){
            min_idx = mid;
            high = mid - 1;

        }
        else {
            low = mid + 1;
        }
    }
    return min_idx;
}