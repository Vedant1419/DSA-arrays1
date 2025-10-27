import java.util.Scanner;

class Elementinarray {
  public static boolean ifElementPresent(int arr[] , int target) {
    for (int i=0 ; i<arr.length ; i++) {
      if (arr[i] == target) {
        return true;
      }
    }
    return false;
  }
  public static void main(String[] args) {
      Scanner in = new Scanner(System.in);
      int n = in.nextInt();
      int target = in.nextInt();
      int arr[] = new int[n];

      for (int i=0 ; i<n ; i++) {
        arr[i] = in.nextInt();
      }

      if (ifElementPresent(arr, target) == true) {
        System.out.println("Element is present");
      }
      else {
        System.out.println("Element is not present");
      }

  }
}