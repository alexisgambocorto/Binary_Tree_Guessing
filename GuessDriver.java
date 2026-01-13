/*******************************************************************************
 *Program Name:   CSC 112-303 Final Project
 *Author:         Alexis Gambocorto
 *Date:           5-10-22
 *Course/Section: CSC 112-303
 *Program Description:  
 *   This program is designed to Display a menu with options regarding 
 *   an animal guessing game. It allows the user to start a new game or
 *   Continue an existing Game. The Game has a play and a learning capability
 *   The Computer guesses Y/N questions and the user knows the animal. The
 *   Game Data is stored in a Binary Tree and saved to an external File.        
*********************************************************************************/
import java.io.*;
import java.util.*;

public class GuessDriver 
{
    public static void main(String[] args) 
    {
        int menuChoice = 0;            // User Menu Selection
        String response = " ";         // User Response for questions
        String animalSelection = " ";  // User Animal Choice
        String animalInfo = " ";       // User Given Animal Description
        TreeNode currentNode;          // Temporary Current Node
        boolean hitRightNull = false;  // Right Feild Null
        String question = " ";         // Question To user
        
        
         //Create a Tree
		   BinaryTree tree = new BinaryTree(); 
         
         //Insert a Root node with First question
         TreeNode rootNode = new TreeNode("Is it a mammal?");  
         currentNode = rootNode;  // Initalize the current node to the root                 
         
         //Insert First Computer Guess
         TreeNode dogNode = new TreeNode("Dog");
         rootNode.setLeft(dogNode); //Set Left feild Of Node
          
         //Next Question Computer Question
         TreeNode wingsNode = new TreeNode("Does it have wings?");
         rootNode.setRight(wingsNode); //Set Right feild of Node
         //Insert Bird Node
         TreeNode birdNode = new TreeNode("Bird");
         //Insert Fish Node
         TreeNode fishNode = new TreeNode("Fish");
         
         //Insert Bird into *Yes* (Left Feild)
         wingsNode.setLeft(birdNode);
         //Insert Fish into *No* (Right Feild)
         wingsNode.setRight(fishNode);
         
         tree.setRoot(rootNode); //Send & Set the root node  
         
        //Display Menu                 
        while(menuChoice != 3)
        {
           //Disply Menu Options
           System.out.println("Menu: ");
           System.out.println();
           System.out.println("1. Start a new Game ");
           System.out.println("2. Continue an Existing Game");
           System.out.println("3. Exit");
           System.out.println();
           menuChoice = Keyboard.readInt(); //Capture Menu Option
           currentNode = rootNode; // Initalize the Current to the Root            
           
        //Menu Option One *Start A New Game* 
        if (menuChoice == 1)
        {
            play(currentNode, tree); // Call Play Method
        
        }//End Menu Choice 1
        
        //Menu Option Two *Continue A New Game*
        else if(menuChoice == 2)
        {
            
           tree = tree.treeFromFile(); //Read data 
           
           System.out.println("Game Continuation: ");
           
           if (tree == null)//If tree is empty
           {
               System.out.print("File Not Found"); //Print Not Found
               tree = new BinaryTree();
           }
           
           play(tree.getRoot(), tree); // Call Play Method *Continue Game*
           
        }//End Menu Choice 2 
      }       
    }//End Main
        
 //----------------------------------------------------------------------
 // addInRightNode : If the computer is not Programmed with an answer 
 //                    This Method Prompts the user for their animal 
 //                    Then Learns the Animal and a question to identify
 //----------------------------------------------------------------------
 //      BEGIN addInRightNode:
 //         1. Display "I Give Up Message, Prompt for animal"
 //         2. Read In Animal Selection
 //         3. Display "Enter a question to identify animal" 
 //         4. Create New Node for Animal
 //         5. Create New Node for Idenfitying ?
 //         6. Set left feild With Question
 //         7. Set Right to Name 
 //      END addInRightNode  
 //----------------------------------------------------------------------
    public static void addInRightNode(TreeNode currentNode) 
    {
        String animalSelection = " ";
        String animalInfo = " ";
        
        System.out.println("I give up, Please enter the answer: ");
        animalSelection = Keyboard.readString(); //Read in Animal
                  
        System.out.println("Please enter a question to identify a(n) " + animalSelection);
        animalInfo = Keyboard.readString(); //Read In Question
                  
        TreeNode animalNode = new TreeNode(animalInfo); // Create New Node for Question
        TreeNode animalNameNode = new TreeNode(animalSelection);//Create New Node for Animal
                  
                  
        animalNode.setLeft(animalNameNode); // Set Name to Left
        currentNode.setRight(animalNode); // Set Question to Right
        
    }// End Add in Right Node
    
 //----------------------------------------------------------------- 
 // play : This Method Is the Game Portion, It allows the user to play
 //         The guessing Game
 //-----------------------------------------------------------------
 //      BEGIN play:
 //        1. Declare Variables
 //        2.WHILE node is not Only a Child and boolean is false
 //            Initalize Current Item to Question
 //            3.IF Input Does not Contain "?"
 //               Display "Are you thinking of *animal* ?"
 //            END IF
 //        3. ELSE 
 //            Display Question
 //        END ELSE
 //        4. Initalize respnse w/ User Input
 //        5. IF response is "Yes"
 //            6. IF left node is not null
 //               Initalize Current node w Left
 //            END IF
 //        6. ELSE
 //            7. IF right node is not null
 //               Initalize Current Node with right feild
 //            END IF
 //            8. ELSE
 //               Call Add right Node Method
 //               Initalize Boolean to True
 //            END ELSE
 //         9. IF boolean is false
 //             Display Computer Question
 //             Capture Response
 //             10. IF response is "yes"
 //               Display Computer Won 
 //             11. ELSE 
 //               Call Add Right Node Method
 //             END ELSE
 //             12. ELSE
 //                  Boolean is False
 //             END ELSE
 //          END IF
 //          Call To File Pre Traversal
 //      END play  
 //-----------------------------------------------------------------  
    public static void play(TreeNode currentNode, BinaryTree tree)
    {
      String response = " ";
      boolean hitRightNull = false;
      String question = "";
    
            //While Current node is not a leaf   
            while (!currentNode.isLeaf() && hitRightNull == false) 
            {
                question = currentNode.getItem(); 
               
               if (!currentNode.getItem().contains("?")) // If node is an Animal and not descriptve question
               {               
                   System.out.println("Are you thinking of a(n) " + (currentNode.getItem()) + "?"); // Computer Guess Animal
               } 
               else 
               {
                  System.out.println(question);  // Output Computer Question
               }               
               
                response = Keyboard.readString(); //Capture User Response *Y/N*
               
               if (response.equals("yes") || response.equals("Yes") || response.equals("y") || response.equals("Y")) // If user inputs "Yes"
               {
                  
                  if (currentNode.getLeft() != null) 
                     currentNode = currentNode.getLeft();
               
               }//End IF  
               else 
               {
                  if (currentNode.getRight() != null) 
                  {
                     currentNode = currentNode.getRight();                     
                  }
                  else 
                  {
                     
                     addInRightNode(currentNode);
                     hitRightNull = true;
                       
                  }
               }//End Else         
                                                                        
            }//End while
            
            //If Computer guesses Correctly
            if (hitRightNull == false) 
            {
               System.out.println("Are you thinking of a(n) " + (currentNode.getItem()) + "?"); //Computer Guess
               response = Keyboard.readString();

               System.out.println();
               
               if (response.equals("yes") || response.equals("Yes") || response.equals("y") || response.equals("Y")) // IF input is "Yes"
               {
                  System.out.print("The Computer has won! "); //Display Computer Has Won                
               }
               else 
               {               
                  addInRightNode(currentNode); // Add in New Right Node
               }
            }
            else 
            {
            
               hitRightNull = false;
            }

           String preOrderTraversal = tree.getPreOrderString("", tree.getRoot());
           tree.toFile(preOrderTraversal);

    }//End play Method
           
}//End Class
