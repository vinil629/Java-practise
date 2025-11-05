public class strprb{
    public static void main(String args[]){
        String s="geeksforgeeks";

        int str[]=new int[26];

        for(int i=0;i<s.length();i++){

            str[s.charAt(i)-'a']++;

        }


        for(int i=0;i<26;i++){
            System.out.println((char) (i+'a') + " " + str[i]);
        }
    }
}