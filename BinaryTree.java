import java.io.*;
import java.util.*;

public class BinaryTree
{

	TreeNode node;  		//new nodes
	TreeNode root;  		//root of Tree
	boolean isEmpty;		//is the tree empty?
   
   

  /***********  Constructors  *******************/


  public BinaryTree()
  {//create an empty tree
   		isEmpty = true;			//the tree starts out empty
   		root = null;			//root of tree is null
  }// end constructor


  /***************  Methods  ********************/

   public void insertValue(String data)
   {
	 //initiate call to recursive insert function
     root = insert(root, data);  //updates root if tree is empty
   }

   private TreeNode insert(TreeNode newNode, String data)
   {
   	//recursive insert function
       if (newNode == null) //base case - reached null pointer
       {
         newNode = new TreeNode(data); //insert node
       }
       else //general case - find position
       {
         if (data.equals(newNode.getItem()))
         {
   		//if data is less than current node - move to left
           newNode.setLeft(insert(newNode.getLeft(), data));
         }
         else
         {
   		//if data is greater than or equal to current node - move to right
           newNode.setRight(insert(newNode.getRight(), data));
         }
       }
   
       return(newNode); // in any case, return the new pointer to the caller
     }
     
 //----------------------------------------------------------------- 
 // setRoot : Sets Root of tree
 //-----------------------------------------------------------------
 //      BEGIN setRoot:
 //        1.Initalize Root to node
 //      END setRoot  
 //----------------------------------------------------------------- 
   public void setRoot(TreeNode node)
   {
      root = node;
   }
   
 //----------------------------------------------------------------- 
 // rootRetun : Returns Root
 //-----------------------------------------------------------------
 //      BEGIN rootReturn:
 //        1.Return root
 //      END rootReturn  
 //----------------------------------------------------------------- 
   public TreeNode rootReturn()
   {
      return root;   
   
   }
  
 //----------------------------------------------------------------- 
 // toFileInorder : Saves to File in Order
 //-----------------------------------------------------------------
 //      BEGIN toFileInorder:
 //        1.Initalize string to empty
 //        2.IF node is not null
 //            Initalize preString Left Node
 //            Initalize preString Right Node
 //        END IF
 //      Return preString
 //      END toFileInorder 
 //----------------------------------------------------------------- 
  public String toFileInorder(TreeNode node)
  {
     String preString = "";
         
      if (node != null)
      {
         preString = preString + node.getValue() + ":" + node.getItem() +"\n";
	  
		   //keep moving to the left until no more data
	  	   preString = preString + toFileInorder(node.getLeft());
  	  
           //now move to the right
	  		  //keep traveling right until no more data
		   preString = preString + toFileInorder(node.getRight());
      }//End If
      
     return preString;
     
  }//end toFileInorder

 //----------------------------------------------------------------- 
 // fromFileTree : This Method Reads the data in from the file
 //                  Using a semicolon to split and read data
 //-----------------------------------------------------------------
 //      BEGIN fromFileTree:
 //        1.Initalize Variables
 //        2.While Scanner has next Line
 //            Split Data with Colon
 //            Assign Index Values 0,1,2
 //            Initalize leftNode to null
 //            Initalize rightNode to null
 //            3.IF leftNode equals null
 //               initalize leftNode to null
 //            END IF
 //            4.ELSE
 //               New Left Node
 //            END ELSE
 //            3.IF rightNode equals null
 //               initalize rightNode to null
 //            END IF
 //            4.ELSE
 //               New Right Node
 //            END ELSE
 //            5. New treeNode Set Left & Right
 //            6.IF line_Counter plus one is equal to one
 //               Set Root Node
 //            END IF
 //            7.ELSE
 //               Call Traverse and Insert Method
 //            END ELSE
 //        END While
 //      Return binaryTree
 //      END fromFIleTree 
 //----------------------------------------------------------------- 
   public BinaryTree fromFileTree(Scanner scanner) 
   {
        //Initalize Variables
        int line_counter = 1;
        BinaryTree binaryTree = new BinaryTree();
      
      
       while (scanner.hasNextLine()) 
       {

           String data = scanner.nextLine().trim();

           String[] nodes = data.split(":"); //Split with Colon
           String current = nodes[0];  //Initalize to 0
           String left  = nodes[1];    //Initalize to 1
           String right  = nodes[2];   //Iinitalize to 2

           TreeNode leftNode = null; //Initalize to Null
           TreeNode rightNode = null;//Initalize to Null

           if (left.equals("null")) // If left is Null
           {
               leftNode = null;
           }
           else 
           {
               leftNode = new TreeNode(left); // Create New Left
           }
           if (right.equals("null"))  // If right is null 
           {
               rightNode = null;  
           }
           else 
           {
               rightNode = new TreeNode(right); // Create New Right
           }
           
           TreeNode node = new TreeNode(current, leftNode, rightNode); // Create New Node

           if (line_counter++ == 1) 
           {
               binaryTree.setRoot(node); //Set Root
           }
           else 
           {
                traverseAndInsert(binaryTree.getRoot(), node); // Call Insert and Traverse
           }
           
        }//End While
        return binaryTree;
     }//End fromFile Tree
 //----------------------------------------------------------------- 
 // treeFromFile : Saves to File in Order
 //-----------------------------------------------------------------
 //      BEGIN toFileInorder:
 //        1. Initalize treeFile to File
 //        2.TRY
 //            Scan in File
 //            Return binaryTree
 //        END TRY  
 //        3.CATCH file Not found Exception
 //            Print Line
 //        END CATCH  
 //        Return null
 //      END treeFromFile 
 //----------------------------------------------------------------- 
   public BinaryTree treeFromFile() 
   {
        
       File treeFile = new File("finalProj.txt"); // Initalie new treeFile with File Name

       try 
       {
            Scanner scanner = new Scanner(treeFile);  //Scan in treeFile
            BinaryTree binaryTree = fromFileTree(scanner);
            return binaryTree;   

       } 
       catch (FileNotFoundException e) //File not Found
       {
            e.printStackTrace();
       }
       return null;
    }//End FromFile
    
 //----------------------------------------------------------------- 
 // traverseAndInsert : Returns Root
 //-----------------------------------------------------------------
 //      BEGIN traverseAndInsert:
 //        1.IF left node is not null
 //           Recursive call Left TreeNode insert and traverse 
 //        END IF
 //        2.IF right node is not null
 //           Recursive call Right TreeNode insert and traverse 
 //        END IF
 //        3.IF Node is equal to item
 //            Set Left Node
 //            Set Right Node
 //        END IF
 //      END traverseAndInsert  
 //----------------------------------------------------------------- 
   public void traverseAndInsert(TreeNode node, TreeNode toInsert) 
   {
        if (node.getLeft() != null)
        {
            traverseAndInsert(node.getLeft(), toInsert);
        }

        if (node.getRight() != null)
        {
            traverseAndInsert(node.getRight(), toInsert);
        }

        String nodeValue = node.getItem();
        if (nodeValue.equals(toInsert.getItem())) 
        {
            node.setLeft(toInsert.getLeft());
            node.setRight(toInsert.getRight());
        }
    }//End Traverse and Insert
 
 
 //----------------------------------------------------------------- 
 // toFile : Returns Root
 //-----------------------------------------------------------------
 //      BEGIN toFile:
 //        1. Initalize New File to the File
 //        2.TRY
 //            Read And Write File
 //        END TRY
 //        3. CATCH
 //            Exception Message
 //      END toFile  
 //----------------------------------------------------------------- 
   public void toFile(String string) 
   {
       
       File treeFile = new File("finalProj.txt"); 

       try 
       {
           BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(treeFile)); //Write to File
           bufferedWriter.write(string); 
           bufferedWriter.close();
       } 
       catch (IOException e) //Exception Message
       {
           e.printStackTrace();
       }
    }//End toFile

 //----------------------------------------------------------------- 
 // getPreOrderString : Puts data in file in preOrder and Initalizes
 //                     The feilds of the data (EX "Turtle left:null")
 //-----------------------------------------------------------------
 //      BEGIN getPreOrderString:
 //        1. Initalize String to Node
 //        2.IF Left Node is not equal to Null
 //          Concatenate string to a colon and Left Feild
 //        END IF
 //        3.ELSE
 //          Initalize String to ":null"
 //        END ELSE
 //        4.IF Right Node is not equal to Null
 //          Concatenate string to a colon and Right Feild
 //        END IF
 //        5.ELSE
 //          Initalize String to ":null"
 //        END ELSE
 //        6.IF left node is not null
 //           Recursive Call Preorder Method & Get Left
 //         END IF
 //        7.IF right node is not null
 //           Recursive Call Preorder Method & Get Right
 //         END IF
 //         Return String
 //      END getPreOrderString  
 //----------------------------------------------------------------- 
   public String getPreOrderString(String string, TreeNode node) 
   {

       string = string + node.getItem();
       
       if (node.getLeft() != null) 
       {
           string = string + ":" + node.getLeft().getItem(); //Concateate Left Feild
       }
       else 
       {
           string = string + ":null"; //Inialize left to Null
       }
       if (node.getRight() != null) 
       {
           string = string + ":" + node.getRight().getItem() + "\n"; //Concateate Left Feild
       }
       else 
       {
           string = string + ":null\n"; //Initalixe right to Null
       }

       if (node.getLeft() != null) //If Left is Null
       {
           //keep moving to the left until no more data
           string = getPreOrderString(string, node.getLeft());
       }

       if (node.getRight() != null) //If Right is Null
       {
           //keep traveling right until no more data
           string = getPreOrderString(string, node.getRight());
       }

        return string;
   }//End Preorder String

 //----------------------------------------------------------------- 
 // getRoot : Returns Root
 //-----------------------------------------------------------------
 //      BEGIN getRoot:
 //        1.Return root
 //      END getRoot  
 //----------------------------------------------------------------- 
   public TreeNode getRoot() 
   {
       return root;
   }//End getRoot
    
}//End BinaryTree