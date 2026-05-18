import java.util.Scanner;

public class InsertAtPosition {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); 
        
        int n = sc.nextInt(); 
        int arr[] = new int[n]; 
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        
        int position = sc.nextInt(); 
        int x = sc.nextInt(); 
        
        int newArr[] = new int[n+1]; 
        for(int i=0; i<position; i++){
            newArr[i] = arr[i]; 
        }

        newArr[position] = x; 

        for(int i=position; i<n; i++){
            newArr[i+1] = arr[i]; 
        }

        for(int i=0; i<newArr.length; i++){
            System.out.print(newArr[i] + " ");
        }
    }
}
