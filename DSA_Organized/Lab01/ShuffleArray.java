 class ShuffleArray{
    public static void main(String[] args) {
        int arr1[] = {1, 2, 3, 4, 5, 6};
        int result[] = new int[arr1.length];
       int n= arr1.length;
         for(int  i = 0; i <arr1.length; i++ ){
            result[i*2] = arr1[i];
            result[i*2 +1] = arr1[arr1.length + i];
        }
    }
 }