package TrywithMultipleCatch;
//If parent catch comes first, child catch never executes.
/*
class Test{
    public static void main(String[] args) {
        try{
            System.out.println(10/0);
        }
        catch(Exception e){
            System.out.println("Exception");
        }
        catch(ArithmeticException e){
            System.out.println("Arithmatic Exception");
        }
    }
}
*/
class Test {

    public static void main(String[] args) {

        try {

            System.out.println(10 / 0);

        }
        catch (ArithmeticException e) {

            System.out.println("Arithmetic Exception");
        }
        catch (Exception e) {

            System.out.println("Exception");
        }
    }
}