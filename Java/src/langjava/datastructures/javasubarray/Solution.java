package langjava.datastructures.javasubarray;

import java.util.Scanner;

class Solution {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int arrLength = scanner.nextInt();
        int[] arr = new int[arrLength];
        for(int i = 0; i < arrLength; i++) {
            arr[i] = scanner.nextInt();
        }

        int negativeSubArrays = 0;
        for(int start = 0; start < arr.length; start++) {
            int sum = 0;
            for(int end = start; end < arr.length; end++) {
                sum += arr[end];
                if(sum < 0) {
                    negativeSubArrays++;
                }
            }
        }

        System.out.println(negativeSubArrays);
    }
}

// OLD

//public static void main(String[] args) {
//    /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
//    Scanner scanner = new Scanner(System.in);
//    int arrLength = scanner.nextInt();
//    int[] arr = new int[arrLength];
//    // populate array
//    for(int i = 0; i < arrLength; i++) {
//        arr[i] = scanner.nextInt();
//    }
//    // create contiguous sub arrays
//    // size: from 1 to arrLength
//    // i = 0 to < length:
//    int maxBucket = arrLength;
//    // counter to hold negative results
//    int negativeSubArrays = 0;
//    ArrayList<Integer> buckets = new ArrayList<>();
//    for(int iter = 1; iter <= maxBucket; iter++) {
//        // create contiguous arrays of size 'iter' each time
//        buckets.clear();
//
//        // for (int curr = 0; curr < iter; curr++) {
//        //     buckets.add(arr[curr]);
//        // }
//        for(int curr = 0; curr < arr.length; curr++) {
//            if(buckets.size() == iter) {
//                // once all added - pass arraylist to helper method and calculate result
//                if(isSubArrayNegative(buckets)) {
//                    negativeSubArrays++;
//                }
//                buckets.clear();
//                break;
//            }
//            buckets.add(arr[curr]);
//        }
//        // // once all added - pass arraylist to helper method and calculate result
//        // if(isSubArrayNegative(buckets)) {
//        //     negativeSubArrays++;
//        // }
//        // buckets.clear();
//    }
//    System.out.println(negativeSubArrays);
//}
//
//private static boolean isSubArrayNegative(ArrayList<Integer> subArr) {
//    int sum = 0;
//    for(int x: subArr) {
//        sum += x;
//    }
//    return sum < 0;
//}