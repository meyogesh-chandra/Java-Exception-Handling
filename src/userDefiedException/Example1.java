package userDefiedException;

class TooYoungException extends RuntimeException{
    TooYoungException(String msg){
        super(msg);
    }
}
class TooOldException extends RuntimeException{
    TooOldException(String msg){
        super(msg);
    }
}
class Test{
    public static void main(String[] args){
        int age = 26;
        if(age>60){
            throw new TooYoungException("Please wait some more time you will get perfect match");

        }
        else if(age<18){
            throw new TooOldException("Your age already crossed the marriage age, no chance of getting marriage");

        }
        else{
            System.out.println("Thanks for registering ,you will recieve update soon ");
        }
    }
}