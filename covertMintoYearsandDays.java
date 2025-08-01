import java.lang.*;
import java.util.Scanner;
class covertMintoYearsandDays
{
	public static void main (String args[])
	{
		Scanner sc = new Scanner(System.in);
 		long n=sc.nextInt();
		int d=(int)(n/1440);
		int y=d/365;
		int cd=d%365;
		System.out.println(n+"minutes is "+y+"years and "+cd+"days");
	}
}
