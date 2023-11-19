public class ReturnType {

    ReturnTypes operation;
    String value;

    ReturnType(ReturnTypes operation){
        this.operation = operation;
    }
    ReturnType(ReturnTypes operation, String value){
        this.operation = operation;
        this.value = value;
    }

    public String ToString(){
        if (value == null) {
            return "Enum(" + operation + ")";
        }else {
            return "Enum(" + operation + ")" + "EnumValue("+ value +")";
        }
    }




}
