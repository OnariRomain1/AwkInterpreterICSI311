import java.util.LinkedList;

public class ForEachNode extends StatementNode{
	
	Node iteration;
	Node array;
	LinkedList<StatementNode> statement;
	
	ForEachNode(Node iteration,Node array, LinkedList<StatementNode> statement){
		this.iteration = iteration;
		this.array = array;
		this.statement = statement;
	}

	Node getArray(){
		return array;
	}
	Node getIteration(){
		return iteration;
	}
	LinkedList<StatementNode> getStatement(){
		return statement;
	}
	public String toString() {
		return "ForEachNode(" + iteration.toString() + "in" + array.toString() +") {" +  statement.toString() + "}";
	}
	
}
