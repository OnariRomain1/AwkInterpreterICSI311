

public class DeleteNode extends StatementNode {
	Node arrayName;
	
	DeleteNode(Node arrayName){
		this.arrayName = arrayName;
	}
	Node getArrayName(){
		return arrayName;
	}
	
	public String toString(){
		return "DeleteNode(" + arrayName.toString() +")";
	}
}
