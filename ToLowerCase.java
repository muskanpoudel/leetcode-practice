
class ToLowerCase {
    public String toLowerCase(String s) {
        return s.toLowerCase();
    }

    public static void main(String[] args) {
        ToLowerCase solution = new ToLowerCase();
        String s = "Hello World";
        String result = solution.toLowerCase(s);
        System.out.println("Lowercase string: " + result);
    }
}
