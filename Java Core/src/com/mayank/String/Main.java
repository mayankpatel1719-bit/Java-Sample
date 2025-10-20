package com.mayank.String;

public class Main {
    public static void main(String[] args) {
        String a = "study";
        String b = "easy";
        String c = a.concat(b);

        System.out.println(c);

        System.out.println(c.replace("easy", "HARD"));

        /*if (c == "studyeasy"){
            System.out.println("studyeasy");
        }else{
            System.out.println("studyhard");
        }*/

        if (c.equals("studyeasy")){
            System.out.println("study easy");
        }else{
            System.out.println("study hard");
        }
    }
}
