package Recursion;

import java.util.Arrays;

public class NQueens {
    public static void main(String[] args) {
        String[][]mat={
                {"-","-","-","-"},
                {"-","-","-","-"},
                {"-","-","-","-"},
                {"-","-","-","-"}
        };

        boolean[][]flag = {
                {false,false,false},
                {false,false,false},
                {false,false,false},
                {false,false,false}
        };
        nqueens(0,mat,mat.length);
//        for(int i=0;i< mat.length;i++){
//            System.out.println(Arrays.toString(mat[i]));
//        }

    }

    public static void nqueens(int col,String[][]mat,int n){
        if(col>=n){
            for(int i=0;i<n;i++){
                System.out.println(Arrays.toString(mat[i]));
            }
            return;
        }
        for(int r=0;r< mat.length;r++){
            if(isSafe(r,col,mat)){
                mat[r][col]="Q";
                nqueens(col+1,mat,n);
                mat[r][col]="-";
            }
        }
    }

    public static boolean isSafe(int r,int col,String[][]mat){
        int tr=r-1;
        int tc = col-1;
        while(tr>=0 && tc>=0){
            if(mat[tr][tc].equals("Q")){
                return false;
            }
            tr--;
            tc--;
        }
        tr=r+1;
        tc=col-1;
        while (tr<mat.length && tc>=0){
            if(mat[tr][tc].equals("Q")){
                return false;
            }
            tr++;
            tc--;
        }
        tc = col-1;
        while (tc>=0){
            if(mat[r][tc].equals("Q")){
                return false;
            }
            tc--;
        }
        return true;
    }
}
