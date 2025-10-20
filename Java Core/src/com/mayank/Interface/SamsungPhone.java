package com.mayank.Interface;

import com.mayank.Interface.Android;
import com.mayank.Interface.Phone;

public class SamsungPhone implements Phone, Android {
    public String processor(){
        return "SD1010";
    }

    @Override
    public int spaceInGb() {
        return 128;
    }

    @Override
    public String blueTooth() {
        return "Copy and Paste anywhere in Android to Android.";
    }
}
