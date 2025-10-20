package com.mayank.FinalKeyWord;

public class Child {
    /* Final Keyword notes
    * while using Final keyword we are not allowed to reset the value; so we can't use the setter method.
    * If we initialize the value of variable with Final keyword; we are not allowed to use Constructors.
    * e.g. public final int x = 10; in this case we are not allowed to use constructor.
    * we can't reassign the value to same objects; so we need different objects if we need to assign new value.
    * If we use final keyword with any method in that case we cannot override that method at all in ant case.
    * e.g. public final void India()
    * we cannot inherit class with final keyword.
    * e.g. public final class Parent.
    */
    public final int x;

    public Child() {
        this.x = 10;
    }

    public Child(int x) {
        this.x = x;
    }

    public int getX() {
        return x;
    }

}
