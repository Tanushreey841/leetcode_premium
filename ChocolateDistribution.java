import java.util.*;

class ChocolateDistribution {

    public static void findMinDiff(int[] chocolates, int students) {
        // int[] chocolates = {7, 3, 2, 4, 9, 12, 56};
        Arrays.sort(chocolates);
        int end = students - 1;
        int arr[] = new int[end + 1];
        int start = 0;
        int mindiff = Integer.MAX_VALUE;
        int ps = 0;
        int qe = 0;
        for (int i = 0; i < chocolates.length; i++) {
            int diff = chocolates[end] - chocolates[start];
            if (mindiff > diff) {
                mindiff = diff;
                ps = start;
                qe = end;
            }
            start++;
            end++;
            if (end > chocolates.length - 1) {
                break;
            }
        }
        System.out.println("arr is " + Arrays.toString(chocolates));
        int index = 0;
        for (int i = ps; i <= qe; i++) {
            arr[index] = chocolates[i];
            index++;
        }
        System.out.println("arr is " + Arrays.toString(arr));
    }

    public static void main(String[] args) {
        ChocolateDistribution obj = new ChocolateDistribution();
        int[] chocolates = { 7, 6, 2, 4, 9, 12, 56 };
        int students = 3;
        findMinDiff(chocolates, students);
    }
}