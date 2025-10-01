package Structural;

// Component
interface Pizza {
    String getDescription();
    double getCost();
}

// Concrete Component
class PlainPizza implements Pizza {
    public String getDescription() { return "Plain Pizza"; }
    public double getCost() { return 200; }
}

// Decorator
abstract class PizzaDecorator implements Pizza {
    protected Pizza pizza;
    public PizzaDecorator(Pizza pizza) { this.pizza = pizza; }
    public String getDescription() { return pizza.getDescription(); }
    public double getCost() { return pizza.getCost(); }
}

// Concrete Decorators
class Cheese extends PizzaDecorator {
    public Cheese(Pizza pizza) { super(pizza); }
    public String getDescription() { return pizza.getDescription() + ", Cheese"; }
    public double getCost() { return pizza.getCost() + 50; }
}

class Olives extends PizzaDecorator {
    public Olives(Pizza pizza) { super(pizza); }
    public String getDescription() { return pizza.getDescription() + ", Olives"; }
    public double getCost() { return pizza.getCost() + 40; }
}

class Pepperoni extends PizzaDecorator {
    public Pepperoni(Pizza pizza) { super(pizza); }
    public String getDescription() { return pizza.getDescription() + ", Pepperoni"; }
    public double getCost() { return pizza.getCost() + 70; }
}

// Demo
public class DecoratorPizza {
    public static void main(String[] args) {
        Pizza pizza = new PlainPizza();
        System.out.println(pizza.getDescription() + " => Rs." + pizza.getCost());

        pizza = new Cheese(new Olives(new Pepperoni(pizza)));
        System.out.println(pizza.getDescription() + " => Rs." + pizza.getCost());
    }
}

