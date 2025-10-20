package com.mayank.MethodPractice;

class Data<K extends Integer,V extends Name>{
    private K key;
    private V value;

    public Data(K key, V value) {
        this.key = key;
        this.value = value;
    }

    public K getKey() {
        return key;
    }

    public V getValue() {
        return value;
    }

    public <N extends Number,E> void display(N number,E element){
        System.out.println("Number: " + number + " Element: " + element);
    }
}

class Name{
    private String name;

    public Name(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Name{" +
                "name='" + name + '\'' +
                '}';
    }
}

public class Main {
    public static void main(String[] args) {
        Data<Integer,Name> data = new Data<>(19,new Name("Mocker"));
        System.out.println(data);
        data.display(19.12,'$');
    }
}
