
class Demo {
    // #ai-block
    // Function 1
    void addition() {
        int a = 10;
        int b = 20;
        int sum = a + b;

        System.out.println("Addition = " + sum);
    }
        // #ai-block
    // #ai-rework
    // Function 2
    void subtraction() {
        int a = 20;
        int b = 10;
        int sub = a - b;

        System.out.println("Subtraction = " + sub);
    }
    // #ai-block
     // #ai-rework
    // Main function
    public static void main(String[] args) {

        // Creating object of Demo class
        Demo obj = new Demo();

        // Calling functions
        obj.addition();
        obj.subtraction();
    }
}
