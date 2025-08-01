import java.util.Scanner;
import java.lang.*;

class computeBMI
{
  public static void main(String args[])
  {
     Scanner sc =new Scanner(System.in);
     int pounds = sc.nextInt();
     int inches = sc.nextInt();
     double bmi = (pounds*703)/(inches*inches);
     System.out.println(bmi);
  }
}