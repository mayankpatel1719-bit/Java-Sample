public class LoopPractice {
    public static void main(String[] args) {
        for (int i = 0, j = 0; (i < 10) && (j < 10); i++, j++){
            System.out.println("Value of I and J : " +i + " >> " + j);
        }

        System.out.println("--------------");

        int x = 0, y = 0;
        while (x < 10 && y < 10){
            x++;
            y++;
            System.out.println("Value of X and Y : " +x + " >> " + y);
        }
    }
}
