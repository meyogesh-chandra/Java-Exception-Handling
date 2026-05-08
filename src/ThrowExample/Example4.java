package ThrowExample;

class Test4{
    public static void main(String[] args) {
        //throw new Test4();
    }
}

class Tes4 extends RuntimeException{
    public static void main(String[] args) {
        throw new Tes4();
    }
}
