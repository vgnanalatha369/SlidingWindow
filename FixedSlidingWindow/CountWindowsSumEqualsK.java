package FixedSlidingWindow;

class CountWindowsSumEqualsK {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 2, 1};
        int k = 3;
        int target = 6;
        int count = 0;
        int sum = 0;

        for (int i = 0; i < k; i++) {
            sum += arr[i];
        }

        if (sum == target) count++;

        for (int i = k; i < arr.length; i++) {
            sum += arr[i] - arr[i - k];

            if (sum == target) {
                count++;
            }
        }

        System.out.println(count);
    }
}