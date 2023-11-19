import java.util.LinkedList;

public class WhileNode extends StatementNode{
	
	Node condition;
	LinkedList<StatementNode> statement;
	
	WhileNode(Node condition, LinkedList<StatementNode> statement){
		this.condition = condition;
		this.statement = statement;
	}

	Node getCondition(){
		return condition;
	}
	LinkedList<StatementNode> getStatement(){
		return statement;
	}
	public String toString() {
		return "WhileNode (" + condition.toString() +") {" + statement.toString() +"}"; 
	}
}
