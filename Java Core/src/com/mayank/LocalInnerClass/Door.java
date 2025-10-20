package com.mayank.LocalInnerClass;

public class Door {
    public boolean isLocked(String key){

        class Lock{ // Local Inner Class

            public boolean isLocked(String key){

                if (key.equals("qwerty")){
                    return false;
                }else{
                    return true;
                }
            }
        }
        return new Lock().isLocked(key); // Anonymous Class
    }
}
