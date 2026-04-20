package StringTree;

public class ValueDoesntExistException extends Exception {
    public String value;
    public ValueDoesntExistException(String value){
        this.value=value;
    }
    public String getMessage(){
        return "Ten string nie istnieje";
    }
}
