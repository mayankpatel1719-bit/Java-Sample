package com.mayank.InnerClass;

public class Shop {
    Lock lock = new Lock();

    public void shopStatus(){
        if (lock.isLocking()){
            System.out.println("Shop is Closed.");
        }
        else{
            System.out.println("Shop is Open.");
        }
    }

    public Lock getLock() {
        return lock;
    }

    public class Lock{
        private boolean locking = true;

        public boolean isLocking() {
            return locking;
        }

        public void setLocking(boolean locking) {
            this.locking = locking;
        }
    }
}
