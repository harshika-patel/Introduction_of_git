package Dec_16;

public class ShiftArray {
    static void main(String[] args) {


        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int[] arr1={};
        int i;
        int l=arr.length;
        for (i = 0; i < l/2; i++) {
         int temp=arr[i];
         arr[i]=arr[l-1-i];
         arr[l-1-i]=temp;
        }
        for(i=0;i<l;i++) {
            System.out.print(arr[i]+" ");
        }
    }
}
