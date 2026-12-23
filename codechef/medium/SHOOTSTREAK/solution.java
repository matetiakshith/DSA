import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-- !=0){
            int n=sc.nextInt();
            String st=sc.next();
            boolean win= st.charAt(0) == '1' ? true : false;
            int score= st.charAt(0) == '1' ? 1 : 0;
            for(int i = 1;i < n; i++){
                if(st.charAt(i) != '0' && win){
                    score+=2;
                }else if(st.charAt(i) != '0' && !win){
                    score++;
                    win=true;
                }else{
                    win=false;
                }
            }
            System.out.println(score);
        }
	}
}
