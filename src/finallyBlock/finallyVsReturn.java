package finallyBlock;


class Test3{
    public static void main(String[] args) {
        try{
            System.out.println("try");
            return;
        }
        catch(Exception e){
            System.out.println("Catch");
        }
        finally{
            System.out.println("finally");
        }
    }
}