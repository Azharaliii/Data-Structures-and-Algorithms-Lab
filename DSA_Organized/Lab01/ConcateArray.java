class ConcateArray{
    // This program concatenates two arrays
    // and prints the result.
    public static void main(String args[]){
        int[] arr1 = {1, 2, 3};
        int[] arr2 = new int[2*arr1.length];

             for(int i=0; i<arr1.length; i++){
                 arr2[i] = arr1[i];
             }
        for(int i=0; i<arr1.length; i++){
            arr2[i + arr1.length] = arr1[i];
        }
        System.out.print("Concatenated Array: ");
        for(int i=0; i<arr2.length; i++){   
            System.out.print(arr2[i] + " ");
        }
    }
}