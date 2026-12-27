public class ReverseeachWords {
    public static void main(String[]args){
        String str="java programming language";
        StringBuilder sb=new StringBuilder();
        String [] words=str.split(" ");
        for(String word:words){
            StringBuilder result=new StringBuilder(word);
                result.reverse();
                sb.append(result).append(" ");
            }
            System.out.print(sb.toString().trim());
        }
    }
    
