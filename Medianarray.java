import java.util.Scanner;

class Medianarray {
  public static void main(String[] args) {
      Scanner in = new Scanner(System.in);
      int n = in.nextInt();      //index of array
      int arr[] = new int[n];    // actual array

      for (int i=0; i<n; i++) {
        arr[i] = in.nextInt();
      }

      if (n%2 != 0) {
        System.out.println(arr[n/2]);
      }
      else {
        double median = (double)(arr[n/2] + arr[(n/2) - 1])/2.0;
        System.out.println(median);
      }
  }
}