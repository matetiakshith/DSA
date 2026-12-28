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
        while(t--!=0){
            int n=sc.nextInt();
            String st=sc.next();
            int index=n-1;
            for(int i=0;i<n-1;i++){
                if(st.charAt(i)>st.charAt(i+1)){
                    index=i;
                    break;
                }
            }
            StringBuilder sb=new StringBuilder();
            for(int i=0;i<n;i++){
                if(i!=index){
                    sb.append(st.charAt(i));
                }
            }
            System.out.println(sb.toString());
        }
	}
}
