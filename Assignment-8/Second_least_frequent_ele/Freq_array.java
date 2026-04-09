class Demo{
    public static void main(String[] args) {
        int[] arr = {1,1,2,2,2,3};
        int max = arr[0];
        for(int i =1;i<arr.length;i++){
            if(arr[i]>max){
                max = arr[i];
            }
        }
        int[] freq = new int[max+1];
        for(int i =0;i<arr.length;i++){
            freq[arr[i]]++;
        }
       
        int Freq_max = arr[0];
        int second_max = arr[0];
        int max_ele = arr[0];
         int sec_ele = arr[0];
        for(int i =0;i<freq.length;i++){
            if(freq[i]>Freq_max){
                sec_ele = max_ele;
                max_ele = i;
                second_max = Freq_max;
                Freq_max = freq[i];
               
            }
            else if(freq[i]>second_max && freq[i]!=Freq_max){
                second_max = freq[i];
                sec_ele = i;
            }
        }
        System.out.print(sec_ele+" ");
      
    }
}