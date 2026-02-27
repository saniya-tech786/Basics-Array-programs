public class Search_ele {
    public static void main(String[] args) {
        int[] arr={3,4,5,6,7,8};

        int ele=3;

        boolean found=false;

        for(int i=0;i<arr.length;i++) {
            if(ele==arr[i]) {
                found=true;
                break;
            }
        }
        if(found) {
            System.out.println("FOUND");
        }else {
            System.out.println("NOT FOUND");
        }
    }
    
}
