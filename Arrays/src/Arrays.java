public class Arrays {
    public static void main(){
        int[] data = {1, 10, 30, 5, 3, 2, 4, 5, 4, 5, 3};
        printArray(data);
        printArray(swapFirstLast(data));
        findAverage(data);
        IO.println(findSmallest(data));
        String[] names = {"Vidur", "Blake", "Isaac", "Harrison"};
        IO.println(isPresent(names, "Logan"));
        IO.println(isPresent(names, "Harrison"));
        IO.println(isInOrder(data));

    }
    public static void printArray(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            IO.print(nums[i] + " ");
        }
        IO.print("\n");
    }
    public static int[] swapFirstLast(int[] nums) {
        int num1 = nums[0];
        int num2 = nums[nums.length-1];
        nums[0] = num2;
        nums[nums.length-1] = num1;
        return nums;
    }
    public static void findAverage(int[] numbers) {
        int total = 0;
        for (int i = 0; i < numbers.length; i ++) {
            total += numbers[i];
        }
        IO.println((double)total/numbers.length);
    }
    public static int findSmallest(int[] numbers) {
        int smallest = numbers[0];
        int smallestIndex = 0;
        for (int i = 0; i < numbers.length; i ++){
            if (numbers[i] < smallest) {
                smallest = numbers[i];
                smallestIndex = i;
            }
        }
        return smallestIndex;
    }
    public static boolean isPresent(String[] strings, String target){
        for (int i = 0; i < strings.length; i ++) {
            if (target.equals(strings[i])) {
                return true;
            }
        }
        return false;
    }
    public static boolean isInOrder(int[] numbers) {
        for (int i = 1; i < numbers.length; i ++){
            if (numbers[i] < numbers[i - 1]) {
                return false;
            }
        }
        return true;
    }
}
