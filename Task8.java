public class Task8 {
    public static void main(String[] args) {
        int[] arr = {4, 2, 4, 3, 2, 4, 2};
        int maxCount = 0;
        int answer = Integer.MAX_VALUE;
        for (int i = 0; i < arr.length; i++) {
            int count = 0;
            for (int j = 0; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    count++;
                }
            }
            if (count > maxCount ||
            (count == maxCount && arr[i] < answer)) {
                maxCount = count;
                answer = arr[i];
            }
        }
        System.out.println(answer);
    }
}
