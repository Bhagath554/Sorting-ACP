import java.util.*;


abstract class PSorter {
    
    public abstract void sort(int[] arr);

    
    public void display(int[] arr) {
        System.out.println(Arrays.toString(arr));
    }
}


class Sorter extends PSorter {
    
    @Override
    public void sort(int[] arr) {
       
        Arrays.sort(arr);
        System.out.print("Ascending Sort (Overridden): ");
        super.display(arr); 
    }

    
    public void sort(int[] arr, boolean descending) {
        if (descending) {
            Arrays.sort(arr);
           
            for (int i = 0; i < arr.length / 2; i++) {
                int temp = arr[i];
                arr[i] = arr[arr.length - 1 - i];
                arr[arr.length - 1 - i] = temp;
            }
            System.out.print("Descending Sort  ");
            super.display(arr);
        } else {
            sort(arr); 
        }
    }
}


public class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements : ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter the array :");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        Sorter sort = new Sorter();

        
        sort.sort(arr.clone());

        
        sort.sort(arr.clone(), true);

        sc.close();
    }
}
