import java.util.LinkedList;

public class DoWhileNode extends StatementNode{
	
	Node condition;
	LinkedList<StatementNode> statement;
	
	DoWhileNode(LinkedList<StatementNode> statement, Node condition){
		this.condition = condition;
		this.statement = statement;
	}


	LinkedList<StatementNode> getStatements(){
		return statement;
	}
	Node getCondition(){
		return condition;
	}

	public String toString() {
		return "Do { " + statement.toString() +  " } while ( " + condition.toString() + " )";
	}
	
}
