package LE4_1;

class DispenserType {
    private int numberOfItems;
    private int cost;
    
    public DispenserType() {
        this.numberOfItems = 50;
        this.cost = 50;
    }
    
    public DispenserType(int setNoOfItems, int setCost) {
        this.numberOfItems = setNoOfItems;
        this.cost = setCost;
    }
    
    public int getNoOfItems() {
        return numberOfItems;
    }
    
    public int getCost() {
        return cost;
    }
    
    public void makeSale() {
        numberOfItems--;
    }
}