
public class AssignmentNode extends StatementNode{
	
	Node target;
	Node Expression;
	
	AssignmentNode(Node target, Node Expression){
		this.target = target;
		this.Expression = Expression;
	}
	
	Node getTarget(){
		return target;
	}
	void setTarget(Node target){
		this.target = target;

	}
	Node getExpression() {
		return Expression;
	}
	
	public String toString(){
		return "Target: " + target.toString() + " Expression: " + Expression.toString();
	}
	
	
	
}
