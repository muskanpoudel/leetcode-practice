
class CheckIfArrayIsSortedAndRotated {
    public boolean check(int[] nums) {
        int rotations = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > nums[(i + 1) % nums.length]) {
                rotations++;
            }
        }
        return rotations <= 1;
    }

    public static void main(String[] args) {
        CheckIfArrayIsSortedAndRotated solution = new CheckIfArrayIsSortedAndRotated();
        int[] nums1 = {3, 4, 5, 1, 2};
        boolean result1 = solution.check(nums1);
        System.out.println("Is the first array sorted and rotated? " + result1);

        int[] nums2 = {2, 1, 3, 4};
        boolean result2 = solution.check(nums2);
        System.out.println("Is the second array sorted and rotated? " + result2);
    }
}
