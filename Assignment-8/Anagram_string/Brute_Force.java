class Demo {
    public static void main(String[] args) {
        String str1 = "heart";
        String str2 = "earth";
        if (str1.length() != str2.length()) {
            System.out.println("false");
            return;
        }
        boolean isAnagram = true;
        for (int i = 0; i < str1.length(); i++) {
            char ch = str1.charAt(i);
            int count1 = 0, count2 = 0;           
            for (int j = 0; j < str1.length(); j++) {
                if (str1.charAt(j) == ch) {
                    count1++;
                }
            }
            for (int j = 0; j < str2.length(); j++) {
                if (str2.charAt(j) == ch) {
                    count2++;
                }
            }
            if (count1 != count2) {
                isAnagram = false;
                break;
            }
        }
        System.out.println(isAnagram);
    }
}