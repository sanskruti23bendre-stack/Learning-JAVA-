//public class addition {
  //  public static void main(){
//int sum=0;
//sum = addition(10,20);
//System.out.println("sum of two numbers is: "+sum);
  //  }
    //public static int addition(int a,int b){
      //  return a+b;
    //}
    
//}


public class addition{
    public static void main(String[] args){                
        int sum = 0;
        Arithmatic obj = new Arithmatic(30, 40);            
        sum = obj.add(10,20);                                
        System.out.println("sum of two numbers is: " + sum);
    }

    static class Arithmatic{                               
        int mutiply=1;
        Arithmatic(){
            System.out.println("inside default constructor");
        }

        Arithmatic(int x,int y){
            System.out.println("inside parameterised constructor");
        }

        int add(int a, int b){                              
            return a + b;
        }
    }
}