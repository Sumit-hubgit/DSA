package contest;

public class LargestInteger {
    public static void main(String[] args) {
        int n=2,s=9;
        if(s==0){
            System.out.println(0);
        }
        int n1 = (int)Math.pow(10,n) - 1;

        for(int i=n1;i>=0;i--){
            boolean found = find(s,i);
            if(found){
                System.out.println(i);
                break;
            }
        }

    }
    public static boolean find(int t,int s){
        int sum=0;
        while(s>0){
            sum+= s%10;
            s=s/10;
        }
        if(sum==t){
            return true;
        }
        return false;
    }
}
