package TryCatchException;

class Test{
    public static void main(String[] args) {
        System.out.println("Statement-1");
        try{// risky code
            System.out.println((100/0));
        }
        catch (ArithmeticException e){// handled code
            System.out.println(100/2);
        }
        System.out.println("Statement-3");
    }
}