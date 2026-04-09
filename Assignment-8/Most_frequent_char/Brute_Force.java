class Demo{
    public static void main(String[]args){
        String str = "apple";
        char maxchar = 'a';
        int maxCount = 0;
        for(int  i=0;i<str.length();i++){
            int count  =0;
            char ch = str.charAt(i);
            for(int j=0;j<str.length();j++){
                if(str.charAt(j) == ch){
                    count++;
                }
            }
            if(count>maxCount){
                maxCount = count;
                maxchar = ch;
            }
        }
        System.out.println(maxchar);
        
    }
}