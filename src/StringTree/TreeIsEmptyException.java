package StringTree;

public class TreeIsEmptyException extends Exception{
    private String value;
    public TreeIsEmptyException(String value){
        this.value=value;
    }
    public String getMessage(){
        return "Nie mozna wykonac tej operacji na pustym drzewie";
    }
}
