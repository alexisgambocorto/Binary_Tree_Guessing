public class TreeNode
{

  /******** Instance Data *************/

  private String item;				//Data field
  private TreeNode leftChild;	//Left Pointer
  private TreeNode rightChild;	//Right Pointer
  private int feildValue;

  /******** Constructors **************/

  public TreeNode()
  {
	//Initializes an empty node
	   item = " ";
	   leftChild  = null;
      rightChild = null;
  }	// end constructor
  

  public TreeNode(String newItem)
  {
  	//Initializes tree node with item and no children.
    item = newItem;
    leftChild  = null;
    rightChild = null;
  } // end constructor
  
 

  public TreeNode(String newItem,
                  TreeNode left, TreeNode right)
  {
  // Initializes tree node with item and
  // the left and right children references.
    item = newItem;
    leftChild  = left;
    rightChild = right;
  }  // end constructor

  /************ Methods *******************/


  public boolean isLeaf() 
  {
      if (leftChild == null && rightChild == null)
          return true;
      return false;      
  }
  
  public boolean hasOnlyOneChild() 
  {
      if ((leftChild == null && rightChild != null) || (leftChild != null && rightChild == null))
          return true;
      return false;    
  
  }

  public String getItem()
  {
  // Returns the item field.
    return item;
  }  // end getItem
   
   public int getValue()
  {
  // Returns the item field.
    return feildValue;
  }  // end getItem

   
  public void setItem(String newItem)
  {
  // Sets the item field to the new value newItem.
  item  = newItem;
  }  // end setItem

  public TreeNode getLeft()
  {
  // Returns the reference to the left child.
    return leftChild;
  }  // end getLeft

  public void setLeft(TreeNode left)
  {
  // Sets the left child reference to left.
    leftChild  = left;
  }  // end setLeft

  public TreeNode getRight()
  {
  // Returns the reference to the right child.
    return rightChild;
  }  // end getRight

  public void setRight(TreeNode right)
  {
  // Sets the right child reference to right.
    rightChild  = right;
  }  // end setRight
  
 }  // end TreeNode