class Twosum {
    public int[] twoSum(int[] numbers, int target) {
      int result[] = new int[2];
      int n = numbers.length;

      int i = 0;
      int j = n - 1;

      while (i <= j) {
        int currentSum = numbers[i] + numbers[j];
        if (currentSum == target) {
          result[0] = i + 1;  // 1 based indexing
          result[1] = j + 1;  // 1 based indexing          (leetcode Question no. 167)

          break;
        }
        else if (currentSum > target) {
          j--;
        }
        else {
          i++;
        }
      }
      return result;
    }
}