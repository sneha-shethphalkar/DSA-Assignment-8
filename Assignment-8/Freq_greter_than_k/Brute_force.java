class Demo{
    public static void main(String[] args) {
        int[] arr = {1,2,2,3,3,3,4,4};
        int target = 2;
        
        

        for(int i =0;i<arr.length;i++){
            int count =0;
            for(int j =0;j<arr.length;j++){
                if(arr[i] == arr[j]){
                    count++;
                }
            }
            if(count>target){
                System.out.print(arr[i]+" ");
            }
        }
       
       
    }
}