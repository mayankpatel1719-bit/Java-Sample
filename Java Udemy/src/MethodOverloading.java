public class MethodOverloading {
    public static void main(String[] args) {
        System.out.println("Area of Square: "+ area(10, 10));
        System.out.println("Area of Square: "+ area(20));
    }
    public static int area(int height, int width)
    {
        return height * width;
    }
    public static int area(int side){
        return side * side;
    }
}
