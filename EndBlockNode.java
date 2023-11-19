
public class EndBlockNode extends BlockNode{

	BlockNode blockNode;
	EndBlockNode(BlockNode blockNode){
		this.blockNode = blockNode;
	}
	
	public String toString() {
		return "EndBlockNode( " + blockNode.toString() +")";
	}
}
