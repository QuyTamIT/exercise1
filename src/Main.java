import java.util.Scanner;

public class Main{

    public static void main(String[] args){

//        Scanner scanner = new Scanner(System.in);
        // 1. Input and output in Java
//        System.out.println("Please enter your name: ");
//        String name = scanner.nextLine();
//        System.out.println("Hello, " + name + "!");

        // 2. Calculate perimeter and area
//        System.out.print("Enter the lenght of the rectangle: ");
//        double lenght = scanner.nextDouble();
//        System.out.print("Enter the width of the rectangle: ");
//        double width = scanner.nextDouble();
//
//        double perimeter = (lenght + width) * 2;
//        double area = lenght * width;
//
//        System.out.println("Lenght " + lenght);
//        System.out.println("Width " + width);
//        System.out.println("Perimeter " + perimeter);
//        System.out.println("Area " +area );

        // 3. Find prime numbers
//        System.out.println("Enter a positive integer: ");
//        int number = scanner.nextInt();
//
//        if (number <= 1){
//            System.out.println(number + " is not a prime number. ");
//        }
//        else {
//            boolean isPrime = true;
//
//            for (int i = 2; i <= Math.sqrt(number); i++ ){
//                if (number % 2 == 0){
//                    isPrime = false;
//                    break;
//                }
//            }
//            if (isPrime){
//                System.out.println(number + " is a prime number.");
//            }
//            else {
//                System.out.println(number + " is a not prime number.");
//            }
//        }

//        Car honda = new Car();
//        honda.setBrand("Honda");
//        honda.setColor("Red");
//        honda.setYear(2020);
//        honda.info();
//        honda.start();
//        honda.brake();
//        honda.stop();
//
//        Car BMW = new Car();
//        BMW.setBrand("BMW");
//        BMW.setColor("Black");
//        BMW.setYear(2015);
//        BMW.info();
//        BMW.start();
//        BMW.brake();
//        BMW.stop();

//         4. Object-Oriented in Java ( next)
//        Student ob = new Student("John",15);
//        Student ob2 = new Student("Steve",16);
//        ob.displayInfo();
//        ob2.displayInfo();

//        5. Allow creating objects, displaying information
            Dog dog = new Dog("Buddy");
            Cat cat = new Cat("Whiskers");

            System.out.println(dog.getName() + " the " + dog.getSpecies());
            dog.makeSound();

            System.out.println(cat.getName() + " the " + cat.getSpecies());
            cat.makeSound();
    }
}
