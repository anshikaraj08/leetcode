
class Solution {

    public void merge(int[] nums, int left, int mid, int right) {
        int i = left;
        int j = mid + 1;

        ArrayList<Integer> temp = new ArrayList<>();

        while (i <= mid && j <= right) {
            if (nums[i] <= nums[j]) {
                temp.add(nums[i++]);
            } else {
                temp.add(nums[j++]);
            }
        }

        while (i <= mid) {
            temp.add(nums[i++]);
        }

        while (j <= right) {
            temp.add(nums[j++]);
        }

        for (int k = left; k <= right; k++) {
            nums[k] = temp.get(k - left);
        }
    }

    public int countPairs(int[] nums, int low, int mid, int high) {
        int count = 0;
        int right = mid + 1;

        for (int i = low; i <= mid; i++) {
            while (right <= high &&
                   (long) nums[i] > 2L * nums[right]) {
                right++;
            }

            count += right - (mid + 1);
        }

        return count;
    }

    public int mergeSort(int[] nums, int left, int right) {
        int count = 0;

        if (left >= right) {
            return count;
        }

        int mid = left + (right - left) / 2;

        count += mergeSort(nums, left, mid);
        count += mergeSort(nums, mid + 1, right);

        count += countPairs(nums, left, mid, right);

        merge(nums, left, mid, right);

        return count;
    }

    public int reversePairs(int[] nums) {
        return mergeSort(nums, 0, nums.length - 1);
    }
}
