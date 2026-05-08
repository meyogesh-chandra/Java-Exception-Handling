package finallyBlock;


class Test4{
    public static void main(String[] args) {
        System.out.println(m1());
    }
    public static int m1(){
        try{
            return 7;
        }
        catch(Exception e){
            return 8;
        }
        finally{
            return 9;
        }
    }
}
