public class ForLoopSample {
    public static void main(String[] args) {

        for (int i = 0; i < 10; i++){
            System.out.println(i);
        }
        System.out.println("..........");
        for (int i = 10; i > 0; i--){
            System.out.println(i);
        }
        System.out.println("..........");
        int j = 0;
        for (;j <= 3; j++){
            System.out.println(j);
        }
        System.out.println("..........");
        int x = 5;
        for (; ; x++){
            if (x > 10){
                break;
            }
            System.out.println(x);
        }
        System.out.println("..........");
        System.out.println(x);
    }
}
