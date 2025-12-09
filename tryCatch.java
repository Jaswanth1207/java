import java.util.Scanner;

public class tryCatch {
      public static void main(String []args){
            while (true){
                  try{
                        Scanner sc = new Scanner(System.in);
                        System.out.print("Enter the no to divide: ");

                        int x = 15;
                        int y = sc.nextInt();
                        int z = x/y;
                        System.err.println("the input you have given is " + y);
                        System.out.println("the output of 15/"+y +" = "+z);
                  }
                  catch(ArithmeticException e){
                        System.out.println("makku ku 0 vaala divide panna mudiyaathu da");
                  }
                  catch(Exception e){
                        System.out.println("thappa solre da mendel");
                  }
                  finally{
                        System.out.println("seri aduthatha solle");
                        System.out.println("");

                  }
            }
      }
}
