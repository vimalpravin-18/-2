import java.util.HashMap;

class countFrequency {
    public void countFrequency(int[] arr) {

        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i < arr.length; i++) {

            if(map.containsKey(arr[i])) {
                map.put(arr[i], map.get(arr[i]) + 1);
            } else {
                map.put(arr[i], 1);
            }
        }

    }
            public static void main(String[] args) {
              System.out.println();
    }
}