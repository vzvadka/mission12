package app.test;

public class Test implements Callback {

    @Override
    public void call(int x) {
        System.out.println("Hello from callback!");
        System.out.println("A + B = " + x );

    }
}
