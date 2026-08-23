package Java_Dsa.Arrays.MultiDimensional_Arrays;

public class rotateImage {
    public static void main(String[] args) {
        int [][] arr = {{1,2,3},{4,5,6},{7,8,9}};
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                int temp = arr[i][j];
                arr[i][j] = arr[j][i];
                arr[j][i] = temp;
            }
        }
        for(int [] a:arr){
            for(int ele:a){
                System.out.print(ele+" ");
            }
            System.out.println();
        }

// p = starting of column and j = ending of the column
        for(int i=0;i<arr.length;i++){
            int p=0 , j=arr[0].length-1;
            while(p<j){
                 int temp = arr[i][p];
                arr[i][p] = arr[i][j];
                arr[i][j] = temp;
                p++;
                j--;
            }
        }
        System.out.println();

        for(int [] a:arr){
            for(int ele:a){
                System.out.print(ele+" ");
            }
            System.out.println();
        }
        System.out.println();

        // for anti clockwise
        //     int p=0 , j=arr.length-1;
        //         while(p<j){
        //              int[] temp = arr[p];
        //             arr[p] = arr[j];
        //             arr[j] = temp;
        //             p++;
        //             j--;
        //         }
        // for(int [] a:arr){
        //     for(int ele:a){
        //         System.out.print(ele+" ");
        //     }
        //     System.out.println();
        // }
    }
}