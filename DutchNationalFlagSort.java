import java.util.Arrays;

public class DutchNationalFlagSort {

    // Method to sort colors (0,1,2) in-place
    public void sortColors(int[] nums) {
        int low = 0, mid = 0, high = nums.length - 1;

        while (mid <= high) {
            if (nums[mid] == 0) {
                swap(nums, low, mid);
                low++;
                mid++;
            } 
            else if (nums[mid] == 1) {
                mid++;
            } 
            else { // nums[mid] == 2
                swap(nums, mid, high);
                high--;
            }
        }
    }

    // Helper method to swap two elements
    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    // Main method to test sorting
    public static void main(String[] args) {
        DutchNationalFlagSort sorter = new DutchNationalFlagSort();

        int[] nums = {2, 0, 2, 1, 1, 0};
        System.out.println("Original Array: " + Arrays.toString(nums));

        sorter.sortColors(nums);

        System.out.println("Sorted Array:   " + Arrays.toString(nums));
    }
}