public class Zootopia
 {
      public static void main ( String []args){
            monkey jungle = new monkey();
            jungle.jump();
            jungle.run();
            jungle.eat();

      elephant trunk = new elephant ();
      trunk.sleep();
      }
}

abstract class Mowgly {
      abstract void jump();
      abstract void run();

}

class monkey extends Mowgly{

      void jump() {
            System.out.println("Mowgly jumps tree😃");

      }
      void run() {
            System.out.println("Mowgly runs fast");
      }
      void eat(){
            System.out.println("Mowgly eats banana");
      }
      void sleep(){
            System.out.println("Mowgy sleeps on the tree");
      }


      }


      class elephant extends monkey{

     

      void sleep(){
            System.out.println("elephant sleeps on the rocks");
      }


      }




