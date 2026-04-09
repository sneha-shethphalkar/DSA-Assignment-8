class Demo{
    public static void main(String[] args) {
        int[] arr = {1,2,2,3,3,3,4,4};

        
        int max = arr[0];

        for(int i =1;i<arr.length;i++){
            if(arr[i]>max){
                max = arr[i];
            }
        }
        int []freq = new int[max+1];
        int freq_max = 0;
        int second_max_freq =0;
        int sec_ele = 0;
        int max_ele = 0;
        for(int i =0;i<arr.length;i++){
            freq[arr[i]]++;
        }
        for(int i =0;i<freq.length;i++){
            if(freq[i]>freq_max){
                second_max_freq = freq_max;
                sec_ele = max_ele;

                freq_max = freq[i];
                max_ele = i;
            }
            else if(freq[i]<freq_max && freq[i]>second_max_freq){
                second_max_freq = freq[i];
                sec_ele = i;
            }
        }
        System.out.println("Second highest frequency element: " + sec_ele);
    }
}