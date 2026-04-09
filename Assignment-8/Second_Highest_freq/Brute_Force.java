
class Demo {
    public static void main(String[] args) {
        int[] arr = {1,2,2,3,3,3,4,4};

        int max_count = 0;
        int sec_count = 0;
        int max_element = 0;
        int expected = 0;

        for (int i = 0; i < arr.length; i++) {
            int count = 0;

            for (int j = 0; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    count++;
                }
            }

            if (count > max_count) {
                sec_count = max_count;
             expected = max_element;

                max_count = count;
                max_element = arr[i];
            } 
            else if (count < max_count && count > sec_count) {
                sec_count = count;
             expected = arr[i];
            }
        }

        System.out.println("Second highest frequency element is : " + expected);
    }
}
