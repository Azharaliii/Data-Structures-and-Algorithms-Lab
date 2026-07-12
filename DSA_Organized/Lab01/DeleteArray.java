class DeleteArray{
    public static void main(String[] args) {
        //array element deletion
        int[] arr = {1, 2, 3, 4, 5};
        for(int i=0 ; i< arr.length ; i++){
            if(arr[i] == 3){
                for(int j=i ; j<arr.length-1 ; j++){
                    arr[j] = arr[j+1];
                }
                break;        }
        }
    }
}