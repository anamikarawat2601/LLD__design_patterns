package Factory_Design_Pattern;

abstract class Burger{
    public abstract void prepare();
    
};


 class BasicBurger extends Burger{
    @Override
    public void prepare(){
        System.out.println("this is BasicBurger");
    }
 };
 class StandardBurgur extends Burger{
    @Override
    public void prepare(){
        System.out.println("this is Standard Burger");
    }
 };

 class PremiumBurgur extends Burger{
    @Override
    public void prepare(){
        System.out.println("this is Premium Burger");
    }
 };


 class BurgerFactory{
    public Burger createBurger(String s){
        if(s=="basic"){
          return new BasicBurger();
        }else if(s=="standard"){
             return new StandardBurgur();
        }else if(s=="premium"){
           return new PremiumBurgur();
        }else{
            System.out.println("Invalid Burger");
            return null;
        }
    }
 }












public class SimpleFactory {
    public static void main(String[] args) {
        String type="standard";
        BurgerFactory myburgerfactory=new BurgerFactory();
        Burger burger= myburgerfactory.createBurger(type);
        burger.prepare();
        return ;
    }
}
 