public class Pizza {

    private int price;
    private boolean veg;
    private int extraCheesePrice = 100;
    private int extraToppingsPrice = 100;
    private int takeAwayPrice = 20;
    private int basePizzaPrice;
    private boolean isExtraCheeseAdded = false;
    private boolean isExtraToppingsAdded = false;
    private boolean isOptedForTakeAway=false;

    public Pizza(boolean veg) {
        this.veg = veg;
        if(this.veg){
            this.price = 300;
        }
        else{
            this.price = 400;
        }
        basePizzaPrice = this.price;
    }

   public void addExtraCheese(){
        isExtraCheeseAdded = true;
     this.price += extraCheesePrice;
   }

    public void addExtraToppings(){
        isExtraToppingsAdded = true;
        this.price += extraToppingsPrice;
    }
    public void takeAway(){
        isOptedForTakeAway = true;
        this.price += takeAwayPrice;
    }

    public void getBill(){
      String bill = "";
      if(isExtraCheeseAdded){
          bill += "Extra cheese added " +extraCheesePrice+ "\n";
      }
      if(isExtraToppingsAdded){
          bill += "Extra toppings added " +extraToppingsPrice+ "\n";
      }
      if(isOptedForTakeAway){
          bill += "Take away opted " +takeAwayPrice+ "\n";
      }
      bill += "Bill "+this.price+"\n";
      System.out.println(bill);
    }
}
