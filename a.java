class Demo {
    //#ai-rework
    //#ai-block
    // Function 1
    void add() {
        int a = 10, b = 20;
        System.out.println("Addition: " + (a + b));
    }
     //#ai-rework
    //#ai-block
    // Function 2
    void subtract() {
        int a = 20, b = 10;
        System.out.println("Subtraction: " + (a - b));
    }
      //#ai-block
    // Function 3
    void multiply() {
        int a = 10, b = 5;
        System.out.println("Multiplication: " + (a * b));
    }

    public static void main(String[] args) {
        Demo obj = new Demo();

        obj.add();
        obj.subtract();
        obj.multiply();
    }
}
