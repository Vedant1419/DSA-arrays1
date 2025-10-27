class Arrayexample {
  public static void print(int arr[] , int a) {
      int n = arr.length;
      System.out.println(arr.length);

      arr[0] = 1000;
      a = 1000;
  }

  public static void main(String[] args) {
      int arr[] = new int[3];
      int a = 1;
      arr[0] = 1;
      arr[1] = 10;
      arr[2] = 100;

      print(arr, a);

      System.out.println(a); 
  }
}