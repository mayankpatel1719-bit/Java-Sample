public class MethodSample {
    public static void main(String[] args) {
        loop(1, 5);
        System.out.println("-----------");
        loop(11, 15);
        System.out.println("Area of Rectangle: "+areaOfRectangle(10, 15));
    }
        public static void loop(int start, int stop){
            for (; start <= stop; start++) {
                System.out.println(start);
            }
        }
    /*
    public static void loop2(){
             for (int i = 11; i < 15; i++) {
                 System.out.println(i);
             }
     }
    */
        public static int areaOfRectangle(int hieght, int width){
            return hieght * width;
        }
}
