
class MaximumNumberOfWordsFoundInSentences {
    public int mostWordsFound(String[] sentences) {
        int max = 0;
        for (String sentence : sentences) {
            max = Math.max(max, sentence.split(" ").length);
        }
        return max;
    }

    public static void main(String[] args) {
        MaximumNumberOfWordsFoundInSentences solution = new MaximumNumberOfWordsFoundInSentences();
        String[] sentences = {"alice and bob love leetcode", "i think so too", "this is great thanks very much"};
        int result = solution.mostWordsFound(sentences);
        System.out.println("Maximum number of words found: " + result);
    }
}
