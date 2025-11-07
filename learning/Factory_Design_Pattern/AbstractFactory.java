package Factory_Design_Pattern;

// ---------------------- Burger classes ----------------------
abstract class Burger {
    public abstract void prepare();
}

class BasicBurger extends Burger {
    @Override
    public void prepare() {
        System.out.println("This is a Basic Burger");
    }
}

class StandardBurger extends Burger {
    @Override
    public void prepare() {
        System.out.println("This is a Standard Burger");
    }
}

class PremiumBurger extends Burger {
    @Override
    public void prepare() {
        System.out.println("This is a Premium Burger");
    }
}

class BasicWheatBurger extends Burger {
    @Override
    public void prepare() {
        System.out.println("This is a Basic Wheat Burger");
    }
}

class StandardWheatBurger extends Burger {
    @Override
    public void prepare() {
        System.out.println("This is a Standard Wheat Burger");
    }
}

class PremiumWheatBurger extends Burger {
    @Override
    public void prepare() {
        System.out.println("This is a Premium Wheat Burger");
    }
}

// ---------------------- GarlicBread classes ----------------------
abstract class GarlicBread {
    public abstract void prepare();
}

class BasicGarlicBread extends GarlicBread {
    @Override
    public void prepare() {
        System.out.println("This is a Basic Garlic Bread");
    }
}

class StandardGarlicBread extends GarlicBread {
    @Override
    public void prepare() {
        System.out.println("This is a Standard Garlic Bread");
    }
}

class PremiumGarlicBread extends GarlicBread {
    @Override
    public void prepare() {
        System.out.println("This is a Premium Garlic Bread");
    }
}

class BasicWheatGarlicBread extends GarlicBread {
    @Override
    public void prepare() {
        System.out.println("This is a Basic Wheat Garlic Bread");
    }
}

class StandardWheatGarlicBread extends GarlicBread {
    @Override
    public void prepare() {
        System.out.println("This is a Standard Wheat Garlic Bread");
    }
}

class PremiumWheatGarlicBread extends GarlicBread {
    @Override
    public void prepare() {
        System.out.println("This is a Premium Wheat Garlic Bread");
    }
}

// ---------------------- Abstract Factory ----------------------
abstract class MealFactory {
    public abstract Burger createBurger(String type);
    public abstract GarlicBread createGarlicBread(String type);
}

// ---------------------- Concrete Factory 1 ----------------------
class Singh extends MealFactory {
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

    @Override
    public GarlicBread createGarlicBread(String type) {
        if (type.equalsIgnoreCase("basic")) {
            return new BasicGarlicBread();
        } else if (type.equalsIgnoreCase("standard")) {
            return new StandardGarlicBread();
        } else if (type.equalsIgnoreCase("premium")) {
            return new PremiumGarlicBread();
        } else {
            System.out.println("Garlic Bread is not available");
            return null;
        }
    }
}

// ---------------------- Concrete Factory 2 ----------------------
class King extends MealFactory {
    @Override
    public Burger createBurger(String type) {
        if (type.equalsIgnoreCase("basic")) {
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

    @Override
    public GarlicBread createGarlicBread(String type) {
        if (type.equalsIgnoreCase("basic")) {
            return new BasicWheatGarlicBread();
        } else if (type.equalsIgnoreCase("standard")) {
            return new StandardWheatGarlicBread();
        } else if (type.equalsIgnoreCase("premium")) {
            return new PremiumWheatGarlicBread();
        } else {
            System.out.println("Garlic Bread is not available");
            return null;
        }
    }
}

// ---------------------- Test Class ----------------------
public class AbstractFactory {
    public static void main(String[] args) {
        // Using Singh Factory
        MealFactory singhFactory = new Singh();
        Burger singhBurger = singhFactory.createBurger("premium");
        GarlicBread singhBread = singhFactory.createGarlicBread("standard");

        singhBurger.prepare();
        singhBread.prepare();

        System.out.println("-----------------------------");

        // Using King Factory
        MealFactory kingFactory = new King();
        Burger kingBurger = kingFactory.createBurger("basic");
        GarlicBread kingBread = kingFactory.createGarlicBread("premium");

        kingBurger.prepare();
        kingBread.prepare();
    }
}
