package com.mayank.New1;

class Data{
    private Object object;

    public Data(Object object) {
        this.object = object;
    }

    public Object getObject() {
        return object;
    }
}

class GenericsData<T>{
    private T data;

    public GenericsData(T data) {
        this.data = data;
    }

    public T getData() {
        return data;
    }
}

public class Main {
    public static void main(String[] args) {

        Data data = new Data("Some Data");
        String x = (String) data.getObject(); // Here typecasting is required.
        System.out.println(x);
        System.out.println("-----------");

        /* Advantage of Generics  */
        GenericsData<String> genericsData = new GenericsData<>("Some Generics Data");
        String y = genericsData.getData();
        System.out.println(y);
    }
}
