
class RichestCustomerWealth {
    public int maximumWealth(int[][] accounts) {
        int maxWealth = 0;
        for (int[] customer : accounts) {
            int currentWealth = 0;
            for (int account : customer) {
                currentWealth += account;
            }
            maxWealth = Math.max(maxWealth, currentWealth);
        }
        return maxWealth;
    }

    public static void main(String[] args) {
        RichestCustomerWealth solution = new RichestCustomerWealth();
        int[][] accounts = {{1, 2, 3}, {3, 2, 1}};
        int result = solution.maximumWealth(accounts);
        System.out.println("Maximum wealth: " + result);
    }
}
