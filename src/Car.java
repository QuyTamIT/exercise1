import java.time.Year;

public class Car {
    private String brand;
    private String color;
    private int year;

    public void start() {
        System.out.println("The car is starting");
    }
    public void stop() {
        System.out.println("The car is stoping");
    }
    public void brake() {
        System.out.println("The car is braking");
    }

    public void info()
    {
        System.out.println("Brand: " + brand);
        System.out.println("Color: " + color);
        System.out.println("Year: " + year);
    }
    public String getBrand(){
        return this.brand;
    }
    public void setBrand(String brand){
        this.brand = brand;
    }
    public String getColor(){
        return this.color;
    }
    public void setColor(String color){
        this.color = color;
    }
    public int getYear(){
        return this.year;
    }
    public void setYear(int year){
        this.year = year;
    }
}
