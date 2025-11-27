
/*
Given an integer n, return true if it is a power of three. Otherwise, return false.

An integer n is a power of three, if there exists an integer x such that n == 3^x.

Example 1:

Input: n = 27
Output: true

Example 2:

Input: n = 0
Output: false

Example 3:

Input: n = 9
Output: true
*/
class PowerOfThree {
    public boolean isPowerOfThree(int n) {
        if (n <= 0) {
            return false;
        }
        while (n % 3 == 0) {
            n /= 3;
        }
        return n == 1;
    }

    public static void main(String[] args) {
        PowerOfThree solution = new PowerOfThree();
        int n1 = 27;
        boolean result1 = solution.isPowerOfThree(n1);
        System.out.println("Is " + n1 + " a power of three? " + result1);

        int n2 = 45;
        boolean result2 = solution.isPowerOfThree(n2);
        System.out.println("Is " + n2 + " a power of three? " + result2);
    }
}
