package StringTree;

public class ValueExistsException extends Exception {
    private String value;
    public ValueExistsException(String value){
        this.value=value;
    }
    public String getMassage(){
         return "Ten string juz zostal dodany";
    }

}
