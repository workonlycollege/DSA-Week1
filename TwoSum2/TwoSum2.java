import java.util.Scanner;
class TwoSum2
{
public static void main(String args[])
{
Scanner sc=new Scanner(System.in);
	int n=sc.nextInt();
	int[] A=new int[n];
	for(int i=0; i<n; i++)A[i]=sc.nextInt();
	int target=sc.nextInt();
	for(int i=0; i<n; i++)
	{
		for(int j=0; j<n; j++)
			if(A[i]+A[j]==target)
			{
				System.out.println("[" +(i+1) +"," +(j+1) +"]");
				break;
			}
		break;
	}
}
}