
public class BeginBlockNode extends BlockNode {
	
	BlockNode blockNode;
	BeginBlockNode(BlockNode blockNode){
		this.blockNode = blockNode;
	}

	public BlockNode getBlockNode(){
		return blockNode;
	}
	
	public String toString() {
		
		return "BeginBlockNode: " + blockNode.toString();
	}

}
