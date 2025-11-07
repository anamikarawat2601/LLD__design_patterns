package practice;
//------------restro------------------
abstract class Restaurant{
 
}

class Sector22 extends Restaurant{

}
class Sector15 extends Restaurant{
    
}

//--------------product-------------
abstract class product{
    public abstract void  prepare();
};

class veg extends product{
    public  void prepare(){
        System.out.println("veg product readyy");
    }
};

class nonveg extends product{
    public void  prepare(){
        System.out.println("nonveg product readyy");
    }
}
class jain extends product{
     public void  prepare(){
        System.out.println("jain  product readyy");
    }
}

public abstract class minizomato {
    
}
 