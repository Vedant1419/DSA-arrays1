import java.util.Scanner;

class Allsubarrays {
  public static void main(String[] args) {
      Scanner in = new Scanner(System.in);
      int n = in.nextInt();
      int arr[] = new int[n];

      for (int i=0; i<n; i++){
        arr[i] = in.nextInt();
      }

      // index fixing concept
      for (int i=0; i<n; i++) {  //   i-->Starting point
      for (int j=i ; j<n ; j++) { // j-->ending point
      for (int k=i ; k<=j; k++) { // k-->subarray --> i to j
      System.out.print(arr[k] + " ");
      }
      System.out.println();
      }
      }
  }
}