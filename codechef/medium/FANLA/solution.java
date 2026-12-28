import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();

        int[] arr=new int[n];

        HashMap<Integer, Integer> first=new HashMap<>();
        HashMap<Integer, Integer> last=new HashMap<>();
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
            if (!first.containsKey(arr[i])){
                first.put(arr[i],i);
            }
            last.put(arr[i],i);
        }
        long sum=0;
        for (int key : first.keySet()){
            sum += last.get(key)-first.get(key);
        }
        System.out.println(sum);
        }
	}
