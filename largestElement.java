public class largestElement {
    public static void main(String[] args) {
        int[] arr = {2,3,4,6,7,8};
        int max = arr[0];

        for(int i=0; i<arr.length; i++) {
            if(max < arr[i]) {
                max = arr[i];
            }
        }
        System.out.println(max);
    }
}
