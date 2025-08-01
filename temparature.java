import java.util.Scanner;
  class temparature
    {
      public static void main ( String[] args)
      {
        
        Scanner in = new Scanner(System.in);
          double n = in.nextDouble();
          double c = ((n-32)*5)/9;
        
        System.out.println(n+"degree F in C is "+c);
      }
    }