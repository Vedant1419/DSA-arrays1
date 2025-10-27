import java.util.Scanner;

class Arraybasics {
  public static void main(String[] args) {
      Scanner in = new Scanner(System.in);

      int n = in.nextInt();
      int arr[] = new int[n];
     // double brr[] = new double[n+1];
     // float crr[] = new float[3];
     // char drr[] = new char[3];

    //  String s[] = new String[3];

      //int vedant  = in.nextInt();
      //System.out.println(arr[n]);

      for (int i=0 ; i<n ; i++) {
        arr[i] = in.nextInt();

      }
      for (int i=0 ; i<n ; i++) {
        System.out.println(arr[i]);
      }
  }
}