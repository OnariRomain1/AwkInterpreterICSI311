

public class ForNode extends StatementNode {
	
	Node initialization;
	Node condition;
	Node increment;
	BlockNode block;
	
	ForNode(Node initialization , Node condition, Node increment, BlockNode block){
		this.initialization = initialization;
		this.condition = condition;
		this.increment = increment;
		this.block = block;
	} 
	
	Boolean getCondition(){
		if (condition != null) {
		return true;
		}
		return false;
	}
	Node getInitialization(){
		return initialization;
	}
	Node getIncrement(){
		return increment;
	}
	BlockNode getBlock(){
		return block;
	}

	public String toString() {
		return "ForNode(" + initialization.toString() +";" + condition.toString() +";"+ increment.toString() + ")"; 
	}
	
}
