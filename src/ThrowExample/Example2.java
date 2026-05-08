package ThrowExample;

class Test1{
    static ArithmeticException e = new ArithmeticException();

    public static void main(String[] args) {
        throw e;
    }
}

class Tes2{
    static ArithmeticException e;

    public static void main(String[] args) {
        throw e;// it will give null pointer exception e refers to null
    }
}