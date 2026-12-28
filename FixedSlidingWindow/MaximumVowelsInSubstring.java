package FixedSlidingWindow;

class MaximumVowelsInSubstring {
    public static void main(String[] args) {
        String s = "abciiidef";
        int k = 3;

        int count = 0;

        for (int i = 0; i < k; i++) {
            if ("aeiou".indexOf(s.charAt(i)) != -1) {
                count++;
            }
        }

        int max = count;

        for (int i = k; i < s.length(); i++) {
            if ("aeiou".indexOf(s.charAt(i - k)) != -1) {
                count--;
            }

            if ("aeiou".indexOf(s.charAt(i)) != -1) {
                count++;
            }

            max = Math.max(max, count);
        }

        System.out.println(max);
    }
}