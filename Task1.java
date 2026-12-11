import java.util.Arrays;

public class Task1 {
    public static void main(String[] args) {
        int[] arr={40,10,20,30};
        int[] temp=arr.clone();
        Arrays.sort(temp);
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<temp.length;j++){
                if(arr[i]==temp[j]){
                    arr[i]=j+1;
                    break;
                }
            }
        }
        System.out.println(Arrays.toString(arr));

    }
    
}
