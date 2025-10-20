public class SwitchCaseSample {
    public static void main(String[] args) {
        int x = 3;
        String y = "B";
        switch (x) {
            case 1 -> System.out.println("X is 1.");
            case 2 -> System.out.println("X is 2.");
            case 3 -> System.out.println("X is 3.");
            default -> System.out.println("X is other than 1, 2, 3.");
        }

        switch (y.toLowerCase()){
            case "a":
                System.out.println("Y is a.");
                break;
            case "b":
                System.out.println("Y is b.");
                break;
            default:
                System.out.println("Y is other than a, b.");
                break;
        }
    }
}
