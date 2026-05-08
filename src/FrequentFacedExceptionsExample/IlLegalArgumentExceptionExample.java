package FrequentFacedExceptionsExample;

class Test7{
    public static void main(String[] args) {
        Thread t = new Thread();
        t.setPriority(10); // valid range is 1 to 10
        t.setPriority(100);
    }
}
