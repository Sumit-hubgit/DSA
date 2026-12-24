package String;

public class MakeString {
    public static void main(String[] args) {
        String s = "iloveyou";
        String[]arr = {"My","you","i","love"};
        int count=0;
        for(int i=0;i<arr.length;i++){
            if(s.contains(arr[i])){
                count+=arr[i].length();
            }
        }
        if(count==s.length()){
            System.out.println("true");
        }
    }
}
