public class ReverseArr {
    public static void main(String[] args) {
        int[] arr = {2,3,35,6,7,788,8};

        for(int i=arr.length-1; i>=0; i--) {
            System.out.print(arr[i]+" ");
        }
    }
}