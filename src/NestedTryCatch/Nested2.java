package NestedTryCatch;



class Test1{
    public static void main(String[] args) {
        try{
            System.out.println("outer Try Block");
            try{
                System.out.println("Inner Try Block");
                System.out.println(10/0);
            }
            catch(NullPointerException e){
                System.out.println("Inner Catch Block");
            }
            System.out.println("Outside of Inner Try-Catch Block");

        }
        catch(Exception e){
            System.out.println("Outer Catch Block");
        }
        finally{
            System.out.println("Outer finally Block");
        }
    }
}

