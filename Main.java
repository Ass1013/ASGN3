import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("TASK's (1-4): ");
        int task = sc.nextInt();

        switch (task) {
            case 1:
                System.out.print("Input string 1 : ");
                String s1 = sc.next();
                System.out.print("Input string 2 : ");
                String s2 = sc.next();

                char[] arr1 = s1.toCharArray();
                char[] arr2 = s2.toCharArray();
                Arrays.sort(arr1);
                Arrays.sort(arr2);

                System.out.print("Output: ");
                if (Arrays.equals(arr1, arr2)) {
                    System.out.println("YES");
                } else {
                    System.out.println("NO");
                }
                break;

            case 2:
                System.out.print("How many elements be in your array: ");
                int n2 = sc.nextInt();
                int[] a2 = new int[n2];

                System.out.print("Enter " + n2 + " elements to array: ");
                for (int i = 0; i < n2; i++) {
                    a2[i] = sc.nextInt();
                }

                System.out.print("Enter k (k-th smallest element ): ");
                int k = sc.nextInt();

                Arrays.sort(a2);
                System.out.println("Output: " + a2[k - 1]);
                break;

            case 3:
                System.out.print("Numbers of valus in array: ");
                int n3 = sc.nextInt();
                int[] a3 = new int[n3];

                System.out.print("Enter " + n3 + " element of array: ");
                for (int i = 0; i < n3; i++) {
                    a3[i] = sc.nextInt();
                }

                Arrays.sort(a3);
                System.out.println("median value: " + a3[n3 / 2]);
                break;

            case 4:
                System.out.print("count of pockets: ");
                int n4 = sc.nextInt();
                int[] weights = new int[n4];

                System.out.print("Enter weights of pockets: ");
                for (int i = 0; i < n4; i++) {
                    weights[i] = sc.nextInt();
                }

                System.out.print("Enter number of days: ");
                int days = sc.nextInt();

                System.out.println("minimum weight capacity : " + shipWithinDays(weights, days));
                break;

            default:
                System.out.println("only 1 , 2 ,3 ,4.");
                break;
        }
    }

    public static int shipWithinDays(int[] weights, int days) {
        int left = 0;
        int right = 0;

        for (int w : weights) {
            left = Math.max(left, w);
            right += w;
        }

        while (left < right) {
            int mid = left + (right - left) / 2;
            if (canShip(weights, days, mid)) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }

    private static boolean canShip(int[] weights, int days, int capacity) {
        int currentDays = 1;
        int currentLoad = 0;

        for (int w : weights) {
            if (currentLoad + w > capacity) {
                currentDays++;
                currentLoad = w;
            } else {
                currentLoad += w;
            }
        }
        return currentDays <= days;
    }
}