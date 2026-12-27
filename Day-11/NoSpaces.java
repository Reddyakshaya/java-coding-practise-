public class NoSpaces {
    public static void main(String[]args){
        String str="My name is akshaya";
        StringBuilder sb=new StringBuilder(str);
        for(int i=0;i<str.length();i++){
            Character ch=str.charAt(i);
            if(ch!=' '){
                sb.append(ch);
            }

        }
        System.out.print(sb);
    }
    
}
