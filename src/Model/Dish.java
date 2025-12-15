package Model;

public class Dish {
    private final String name;
    private final int price;
    private final String category;
    private final String pathFile;
    public Dish(String name, int price, String category, String image){
        this.name = name;
        this.price = price;
        this.category = category;
        this.pathFile = image;
    }
    public String getName(){
        return name;
    }
    public int getPrice(){
        return price;
    }
    public String getCategory(){
        return category;
    }
    public String getPathFile(){
        return pathFile;
    }
    @Override
    public String toString() {
        return name + " | Цена: " + price + "р.";
    }
}
