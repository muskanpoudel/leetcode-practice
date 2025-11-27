
import java.util.Arrays;

class SortAnArray {
    public int[] sortArray(int[] nums) {
        Arrays.sort(nums);
        return nums;
    }

    public static void main(String[] args) {
        SortAnArray solution = new SortAnArray();
        int[] nums = {5, 2, 3, 1};
        int[] sortedNums = solution.sortArray(nums);
        System.out.println("Sorted array: " + Arrays.toString(sortedNums));
    }
}
