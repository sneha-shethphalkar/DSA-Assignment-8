class Demo {
    public static void main(String[] args) {
        int[] arr = {1,1,2,2,2,3};
        int min = Integer.MAX_VALUE; // yaa madhe integer madhe  store honarya paiki saglyat mothi value store hot asti
        int secondmin = min;
        int minElement = -1;
        int secondElement = -1;
        for (int i = 0; i < arr.length; i++) {
            int count = 0;
            for (int j = 0; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    count++;
                }
            }
            if (count < min) {
                secondmin = min;
                secondElement = minElement;
                min = count;
                minElement = arr[i];
            } 
            else if (count > min && count < secondmin) {
                secondmin = count;
                secondElement = arr[i];
            }
        }
        System.out.println(secondElement);
    }
}