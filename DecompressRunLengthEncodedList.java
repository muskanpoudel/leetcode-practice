
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class DecompressRunLengthEncodedList {
    public int[] decompressRLElist(int[] nums) {
        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < nums.length; i += 2) {
            int freq = nums[i];
            int val = nums[i + 1];
            for (int j = 0; j < freq; j++) {
                result.add(val);
            }
        }

        int[] resultArray = new int[result.size()];
        for (int i = 0; i < result.size(); i++) {
            resultArray[i] = result.get(i);
        }
        return resultArray;
    }
    
    public static void main(String[] args) {
        DecompressRunLengthEncodedList solution = new DecompressRunLengthEncodedList();
        int[] nums = {1, 2, 3, 4};
        int[] result = solution.decompressRLElist(nums);
        System.out.println("Decompressed list: " + Arrays.toString(result));
    }
}
