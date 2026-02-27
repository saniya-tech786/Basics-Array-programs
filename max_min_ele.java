public class max_min_ele {
    public static void main(String[] args) {
        int[] arr={2,3,4,5,6,9};
         int max=arr[0];
         int min=arr[0];
        for(int i=0;i<arr.length;i++) {
                   if(max<arr[i]) {
                    max=arr[i];
                   }
                   
        }

        for(int i=0;i<arr.length;i++) {
            if(min>arr[i]) {
                min=arr[i];
            }
        }
        System.out.println(max);
        System.err.println(min);
    }
    
}
