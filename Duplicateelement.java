import java.util.Scanner;

class Duplicateelement {
  public static void main(String[] args) {
      Scanner in = new Scanner(System.in);
      int n = in.nextInt();
      int arr[] = new int[n];

      for (int i=0; i<n ;i++){
        arr[i] = in.nextInt();
      } 

      int maxNumber = 0;
      for(int i=0; i<n; i++) {
        maxNumber = Math.max(maxNumber, arr[i]);
      }
      int freq[] = new int[maxNumber + 1];

      for(int i=0; i<n; i++){
        freq[arr[i]]++;         // frequency array
      }

      int count = 0;
      for(int i=0; i<(maxNumber + 1); i++) {
        if (freq[i] >= 2) {
          count++;                   // duplicate count of element
        }
      }
      System.out.println(count);
  }
}