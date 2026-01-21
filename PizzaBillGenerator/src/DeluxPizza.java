public class DeluxPizza extends Pizza{

    public DeluxPizza(boolean veg) {
        super(veg);
        super.addExtraCheese();
        super.addExtraToppings();
    }

    @Override
    public void addExtraCheese() {
        System.out.println("Extra cheese already included in Deluxe Pizza");
    }

    @Override
    public void addExtraToppings() {
        System.out.println("Extra toppings already included in Deluxe Pizza");
    }
}
