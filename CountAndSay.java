
/*
The count-and-say sequence is a sequence of digit strings defined by the recursive formula:

countAndSay(1) = "1"
countAndSay(n) is the way you would "say" the digit string from countAndSay(n-1), which is then converted into a different digit string.
To determine how you "say" a digit string, split it into the minimal number of groups so that each group is composed of the same character. Then, for each group, say the number of characters, then say the character itself. Finally, concatenate every said group.

For example, the saying and conversion for digit string "3322251":

"33" is two 3's, so "23"
"222" is three 2's, so "32"
"5" is one 5, so "15"
"1" is one 1, so "11"
Concatenate them: "23" + "32" + "15" + "11" = "23321511".

Given a positive integer n, return the nth term of the count-and-say sequence.

Example 1:

Input: n = 1
Output: "1"
Explanation: This is the base case.

Example 2:

Input: n = 4
Output: "1211"
Explanation:
countAndSay(1) = "1"
countAndSay(2) = say "1" = one 1 = "11"
countAndSay(3) = say "11" = two 1's = "21"
countAndSay(4) = say "21" = one 2 + one 1 = "12" + "11" = "1211"
*/
class CountAndSay {
    public String countAndSay(int n) {
        if (n == 1) {
            return "1";
        }
        String prev = countAndSay(n - 1);
        StringBuilder result = new StringBuilder();
        int count = 1;
        for (int i = 0; i < prev.length(); i++) {
            if (i < prev.length() - 1 && prev.charAt(i) == prev.charAt(i + 1)) {
                count++;
            } else {
                result.append(count).append(prev.charAt(i));
                count = 1;
            }
        }
        return result.toString();
    }

    public static void main(String[] args) {
        CountAndSay solution = new CountAndSay();
        int n = 4;
        String result = solution.countAndSay(n);
        System.out.println("The " + n + "th term of the count-and-say sequence is: " + result);
    }
}
