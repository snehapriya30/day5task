public class Task4 {
    public static void main(String[] args) {
        int[] arr={1,3,-1,-3,5,3,6,7};
        int k=3;
        for(int i=0;i<=arr.length-k;i++){
            int max=arr[i];
            for(int j=0;j<i+k;j++){
                if(arr[j]>max){
                    max=arr[j];
                }
            }
            System.out.println(max+" ");
        }

    }
    
}
