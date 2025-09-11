import java.util.Scanner;
public class bubble {
    public static void main(String[] args) {
        //int n=5;
        //int[] arr={67,44,82,17,20};
        Scanner ss = new Scanner(System.in);
        System.out.println("Enter the number of elements");
        int n = ss.nextInt();
        int[] arr=new int[n];
        System.out.println("Enter the elements");
        for (int i = 0; i < n; i++) {
            arr[i] = ss.nextInt();
        }
        
        for ( int i = 0; i < n-1; i++) {
            for (int j = 0; j < n-i-1; j++) {
                if(arr[j]>arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1] =temp;
                    
                }
            }
         
        }  
        System.out.println("Array after sorting");
        //for (int i = 0; k < arr.length; k++) {
          //  System.out.println(arr[k] + " ");
        //}
        //System.out.println();
        for( int num : arr)
            System.out.print(num+ " ");
        }
        
    }
