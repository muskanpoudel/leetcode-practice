
class SubtractTheProductAndSumOfDigitsOfAnInteger {
    public int subtractProductAndSum(int n) {
        int product = 1;
        int sum = 0;
        while (n > 0) {
            int digit = n % 10;
            product *= digit;
            sum += digit;
            n /= 10;
        }
        return product - sum;
    }

    public static void main(String[] args) {
        SubtractTheProductAndSumOfDigitsOfAnInteger solution = new SubtractTheProductAndSumOfDigitsOfAnInteger();
        int n = 234;
        int result = solution.subtractProductAndSum(n);
        System.out.println("Result: " + result);
    }
}
