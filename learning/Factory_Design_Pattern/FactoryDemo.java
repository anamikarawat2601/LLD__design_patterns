package Factory_Design_Pattern;

// ---------------------- Burger classes ----------------------
abstract class Burger {
    public abstract void prepare();
}

class BasicBurger extends Burger {
    @Override
    public void prepare() {
        System.out.println("this is BasicBurger");
    }
}

class StandardBurger extends Burger {
    @Override
    public void prepare() {
        System.out.println("this is Standard Burger");
    }
}

class PremiumBurger extends Burger {
    @Override
    public void prepare() {
        System.out.println("this is Premium Burger");
    }
}

class BasicWheatBurger extends Burger {
    @Override
    public void prepare() {
        System.out.println("this is BasicWheatBurger");
    }
}

class StandardWheatBurger extends Burger {
    @Override
    public void prepare() {
        System.out.println("this is StandardWheatBurger");
    }
}

class PremiumWheatBurger extends Burger {
    @Override
    public void prepare() {
        System.out.println("this is PremiumWheatBurger");
    }
}

// ---------------------- Factory classes ----------------------
abstract class Factory {
    public abstract Burger createBurger(String type);
}

class SinghBurger extends Factory {
    @Override
    public Burger createBurger(String type) {
        if (type.equalsIgnoreCase("basic")) {
            return new BasicBurger();
        } else if (type.equalsIgnoreCase("standard")) {
            return new StandardBurger();
        } else if (type.equalsIgnoreCase("premium")) {
            return new PremiumBurger();
        } else {
            System.out.println("Burger is not available");
            return null;
        }
    }
}

class KingBurger extends Factory {
    @Override
    public Burger createBurger(String type) {
        if (type.equalsIgnoreCase("basicwheat")) {
            return new BasicWheatBurger();
        } else if (type.equalsIgnoreCase("standard")) {
            return new StandardWheatBurger();
        } else if (type.equalsIgnoreCase("premium")) {
            return new PremiumWheatBurger();
        } else {
            System.out.println("Burger is not available");
            return null;
        }
    }
}

// ---------------------- Main class ----------------------
public class FactoryDemo {
    public static void main(String[] args) {
        String type = "basicwheat";  // test with "basic", "standard", etc.
        Factory myfactory = new KingBurger();   // or new SinghBurger()

        Burger burger = myfactory.createBurger(type);

        if (burger != null) {
            burger.prepare();
        }
    }
}
