import java.util.Scanner;

class Evenoddarray {
  public static void main(String[] args) {
      Scanner in = new Scanner(System.in);
      int n = in.nextInt();
      int arr[] = new int[n];

      for(int i=0 ; i<n ; i++) {
        arr[i] = in.nextInt();
      }

      int counteven = 0;
      int countodd = 0;

      for (int i=0 ; i<n ; i++) {
        if (arr[i]%2 == 0) {
          counteven++;
        }
        else {
          countodd++;
        }
      }

      if(counteven > 0) {
        for (int i=0 ; i<n ; i++){
          if (arr[i] % 2 == 0) {
            System.out.print(arr[i] + " ");
          }
        }
        System.out.println();
      }

      if (countodd > 0) {
        for (int i=0 ; i<n ; i++){
          if(arr[i] % 2 != 0) {
            System.out.print(arr[i] + " ");
          }
        }
        System.out.println();
      }
  }
}