class Demo {
    public static void main(String[] args) {

        String str = "Thequickbrownfoxjumpsoverthelazydog";
        str = str.toLowerCase();
        boolean isPangram = true;
        for (char ch = 'a'; ch <= 'z'; ch++) {
            boolean found = false  ;          
            for (int i = 0; i < str.length(); i++) {
                if (str.charAt(i) == ch) {
                    found = true;
                    break;
                }
            }
            if (!found) {
                isPangram = false;
                break;
            }
        }
        if (isPangram) {
            System.out.println("pangram");
        } else {
            System.out.println("not a pangram");
        }
    }
}