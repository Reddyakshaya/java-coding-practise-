public class CountVowels {
    public static void main(String[]args){
        String str="Programming";
        int count=0;
        StringBuilder sb=new StringBuilder(str);
        for(int i=0;i<str.length();i++){
            Character ch=str.charAt(i);
            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'){
                count ++;
            }
            
        }
        System.out.print(count);

    }
    
}
