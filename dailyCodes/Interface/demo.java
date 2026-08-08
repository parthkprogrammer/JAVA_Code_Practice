interface MyInterface {
    int VALUE = 42; // implicitly public static final

    static void greet() {
        System.out.println("Hello from interface!");
    }
}

class Test {
    public static void main(String[] args) {
        // Accessing static variable
        System.out.println(MyInterface.VALUE);  // Output: 42

        // Calling static method
        MyInterface.greet();                   // Output: Hello from interface!
    }
}
