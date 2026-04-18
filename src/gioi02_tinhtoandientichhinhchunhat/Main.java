package gioi02_tinhtoandientichhinhchunhat;

public class Main {
    public static void main(String[] args) {
        Rectangle r1 = new Rectangle(3, 4);
        Rectangle r2 = new Rectangle(5, 2);
        Rectangle r3 = new Rectangle(4.5, 3.5);

        System.out.println("Rectangle 1: " + r1.toString());
        System.out.println("Rectangle 2: " + r2.toString());
        System.out.println("Rectangle 3: " + r3.toString());

        double maxArea = r1.getArea() < r2.getArea() ? r1.getArea() : r2.getArea();
        maxArea = (maxArea > r3.getArea() ? r3.getArea() : maxArea);
        System.out.println("Largest area: " + maxArea);

    }


}
