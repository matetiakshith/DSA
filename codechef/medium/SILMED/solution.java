import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();
        int max=Integer.MIN_VALUE;
        if(a>= b && a>=c){
            System.out.println(Math.max(b,c));
        }
        else if(b>= a && b>=c){
            System.out.println(Math.max(a,c));
        }
        else if(c>=a && c>=b){
            System.out.println(Math.max(a,b));
        }
	}
}
