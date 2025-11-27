
class FindFirstPalindromicStringInTheArray {
    public String firstPalindrome(String[] words) {
        for (String word : words) {
            if (isPalindrome(word)) {
                return word;
            }
        }
        return "";
    }

    private boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public static void main(String[] args) {
        FindFirstPalindromicStringInTheArray solution = new FindFirstPalindromicStringInTheArray();
        String[] words = {"abc", "car", "ada", "racecar", "cool"};
        String result = solution.firstPalindrome(words);
        System.out.println("First palindromic string: " + result);
    }
}
