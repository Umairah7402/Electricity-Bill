/* NUR AIN NAJWA BINTI MUHAMMAD ZAKWAN(293289)
   NUR UMAIRAH BINTI SHAMSUL(292355)
﻿﻿﻿   SALMI BINTI HASSAN (292802) */

import java.util.Scanner;
public class ElectricityBill
{
    public static void main(String[] args)    // MAIN
    {
        final int SIZE_ARRAY = 5;
        
        String[]accNumber = new String[SIZE_ARRAY];
        String[]billDate = new String [SIZE_ARRAY];
        String[]ownerName = new String[SIZE_ARRAY];
        String[]ownerAddress = new String[SIZE_ARRAY];
        double[]arrears = new double[SIZE_ARRAY];
        int[]previousRead = new int[SIZE_ARRAY];
        int[]currentRead = new int[SIZE_ARRAY];
        int[]totalUnit = new int[SIZE_ARRAY];
        double[]currentCharge = new double[SIZE_ARRAY];
        double[]totalBill = new double[SIZE_ARRAY];
        String searchNom;
        int index = -1; // will update to 0 after index++ (**)
        int bilOwner = 0;  //will update to 1 after bilOwner++
        
        boolean proceed = true;
        
        Scanner input = new Scanner(System.in);
        int foundIndex;
        int choice;
        do 
        {
            System.out.println("\nMENU");
            System.out.println("1 - Add data and Calculation");
            System.out.println("2 - Searching data");
            System.out.println("3 - Display data");
            System.out.println("4 - Edit / Update data");
            System.out.println("5 - Delete data");
            System.out.println("6 - Exit");
            System.out.println("Please enter the menu = ");
            choice = input.nextInt();    // input number for choose menu
            
            switch(choice){                  //call method menu, choice=menu
            
                case 1:           //input data
                    index++; //index = index + 1
                    bilOwner++;  // owner= owner + 1
                    System.out.println("The current index = "+index);
                    System.out.println("The current number of owner = "+bilOwner);
                    
                    inputOwnerInformation(index,accNumber,billDate,ownerName,ownerAddress,arrears,previousRead,
                    currentRead,totalUnit,currentCharge,totalBill);

                    System.out.println("");
                    break;
                    
                
                case 2:             //searching use account number
                    System.out.print("Please input the Account Number to be searched = ");
                    searchNom= input.next();
                    
                    foundIndex = searchData (searchNom,accNumber);
                    
                    displayOneRecord(foundIndex,accNumber,billDate,ownerName,
                    ownerAddress,arrears,previousRead,currentRead,totalUnit,currentCharge,totalBill);
                    break;
                    
                
                case 3:             //display all records
                    System.out.println("This is display section");
                    System.out.print("The current index in this display section = "+index);
                    
                    displayData(bilOwner,accNumber,billDate,ownerName,ownerAddress,arrears,previousRead,currentRead,totalUnit,
                    currentCharge,totalBill);
                    break;
                
                case 4:         //edit or update
                    System.out.println("This is update/edit section");
                    System.out.println("Please input the Account Number to be updated = ");
                    searchNom = input.next();
                    
                    foundIndex = searchData(searchNom,accNumber);
                    
                    editData(foundIndex,billDate,ownerName,ownerAddress,arrears,previousRead,
                    currentRead,totalUnit,currentCharge,totalBill);
                    break;
                
                case 5:           //delete
                    System.out.println("This is delete section");
                    System.out.println("Please input the Account Number to be deleted = ");
                    searchNom = input.next();
                    
                    foundIndex = searchData(searchNom,accNumber);
                    
                    deleteData(foundIndex,bilOwner,accNumber,
                    billDate,ownerName,ownerAddress,arrears,previousRead,
                    currentRead,totalUnit,currentCharge,totalBill);
                    index--;
                    bilOwner--;
                    break;  
                
                case 6:     //exit
                    break;
                default:
                    proceed = false;
                    System.out.print("Invalid choice");
                    break;  
            
            }
        }while (choice !=6);
        System.out.println("Thanks for using this system");
    }//main()
    
    public static void inputOwnerInformation(int i,String[]accNumber,String[]billDate,String[]ownerName,
            String[]ownerAddress,double[]arrears,int[]previousRead,int[]currentRead ,int[]totalUnit, double[]currentCharge ,
            double[]totalBill )
    {
        Scanner input = new Scanner(System.in);
        
        System.out.println("Input Account Number    : ");
        accNumber[i] = input.next();                         // save acc num to array
        
        System.out.println("Input Bill Date         : ");
        billDate[i] = input.next();                         // save bill date into array
        
        System.out.println("Input Owner Name        : ");
        ownerName[i] = input.next() + input.nextLine();    // save owner name into array
        
        System.out.println("Input Owner Address     : ");
        ownerAddress[i] = input.next() + input.nextLine();   // save owner address into array
        
        System.out.println("Input arrears           : ");
        arrears[i] = input.nextDouble();                     // save arrears into array
        
        System.out.println("Input Previous Reading  : ");
        previousRead[i] = input.nextInt();                   //save prev reading into array
        
        System.out.println("Input Current Reading   : ");    // save current reading into array
        currentRead[i] = input.nextInt();
        
         totalUnit[i] = currentRead[i]-previousRead[i];
         currentCharge[i] = calculateCurrentCharge(i, totalUnit);
         totalBill[i] = arrears[i] + currentCharge[i];
         
        System.out.println("The record has been saved succesfully in the array");
    }
    

    public static double calculateCurrentCharge(int i,int[]totalUnit )   //method calculate current charge (call dlm input info.)
    {
        double currentCharge=0.00;
        final double RATE1=0.218,RATE2=0.334,RATE3=0.516,RATE4=0.546,RATE5=0.571;

        if(totalUnit[i]>1 && totalUnit[i]<=200)
        {
            currentCharge=((double)totalUnit[i]*RATE1);
        }else if(totalUnit[i]>201 && totalUnit[i]<=300)
        {
            currentCharge=(((double)totalUnit[i]-200)*RATE2)+(200*RATE1);
        }else if(totalUnit[i]>301 && totalUnit[i]<=600)
        {
            currentCharge=(((double)totalUnit[i]-300)*RATE3)+(100*RATE2)+(200*RATE1);
        }else if(totalUnit[i]>601 && totalUnit[i]<=900)
        {
            currentCharge=(((double)totalUnit[i]-600)*RATE4)+(300*RATE3)+(100*RATE2)+(200*RATE1);
        }else if(totalUnit[i]>901)
        {
            currentCharge=(((double)totalUnit[i]-900)*RATE5)+(300*RATE4)+(300*RATE3)+(100*RATE2)+(200*RATE1);
        }
        return currentCharge;
    }
    
    public static int searchData(String searchNom, String[]accNumber)   // method search data (call in case2:search data)
    {
        int foundIndex = -1;    //-1 refer to data not found
        
        for(int i=0;i<accNumber.length;i++)
        {
            if(accNumber[i]!= null)
            {
                if (accNumber[i].equals(searchNom)) //equal for string
                {
                foundIndex = i;
                break;
                }
            }
        }
        return foundIndex;
    } // close for method search data
    
    public static void displayOneRecord(int foundIndex,String[]accNumber,String[]billDate,String[]ownerName,
            String[]ownerAddress,double[]arrears,int[]previousRead,int[]currentRead,int[]totalUnit,
            double[]currentCharge,double[]totalBill)  //method display record, call in case2=searching if acc number's search found
    {
        if(foundIndex == -1)
            System.out.println("The data does not exist");
        else
        {
                    System.out.println("==================================================================||");
                    System.out.printf(" Account Number: %-15s\tDate: %s\t\t||\n|| Name: %-50s\t||\n|| Address: %-50s\t||\n|| Meter reading (previous): %-10d\t" ,accNumber[foundIndex],billDate[foundIndex],ownerName[foundIndex],ownerAddress[foundIndex],previousRead[foundIndex]);
                    System.out.printf( "(current): %-10d\t||\n||\t\t\t\t\t\t\t\t||\n|| Total unit\t\t: %-10d\t\t\t\t||\n|| Current charge\t: RM %-10.2f\t\t\t\t||\n||",currentRead[foundIndex],totalUnit[foundIndex],currentCharge[foundIndex]);
                    System.out.printf ("Arrears\t\t: RM %-10.2f\t\t\t\t||\n||\t\t\t-----------\t\t\t\t||\n|| Total bill\t\t: RM %-10.2f\t\t\t\t||\n" ,arrears[foundIndex],totalBill[foundIndex]);
                    System.out.println("==================================================================\n\n");

        }  
    }    // close for method display one record
    
    public static void displayData(int bilOwner,String[]accNumber,String[]billDate,String[]ownerName,
            String[]ownerAddress,double[]arrears,int[]previousRead,int[]currentRead,int[]totalUnit,
            double[]currentCharge,double[]totalBill)
    {
        System.out.println("The number of owner(s) = "+bilOwner);  //if user directly choose case3 in menu, will display this
        if (bilOwner==0)
        {
            System.out.println("There is no owner yet in the array. Select menu=1 to add data");
        }
        else
          for (int i=0;i<accNumber.length;i++)
          {
            if (accNumber[i]!=null) //null ( is equal to 0 for string)
            {
           
                  System.out.println("==================================================================||");
                  System.out.printf(" Account Number: %-15s\tDate: %s\t\t||\n|| Name: %-50s\t||\n|| Address: %-50s\t||\n|| Meter reading (previous): %-10d\t" ,accNumber[i],billDate[i],ownerName[i],ownerAddress[i],previousRead[i]);
                  System.out.printf( "(current): %-10d\t||\n||\t\t\t\t\t\t\t\t||\n|| Total unit\t\t: %-10d\t\t\t\t||\n|| Current charge\t: RM %-10.2f\t\t\t\t||\n||",currentRead[i],totalUnit[i],currentCharge[i]);
                  System.out.printf ("Arrears\t\t: RM %-10.2f\t\t\t\t||\n||\t\t\t-----------\t\t\t\t||\n|| Total bill\t\t: RM %-10.2f\t\t\t\t||\n" ,arrears[i],totalBill[i]);
                  System.out.println("==================================================================\n\n");
            }
          }
   }
    
    public static void editData(int foundIndex,String[]billDate,String[]ownerName,
            String[]ownerAddress,double[]arrears,int[]previousRead,int[]currentRead,int[]totalUnit,
            double[]currentCharge,double[]totalBill)
    {
        Scanner input = new Scanner(System.in);
        
        if(foundIndex == -1)
            System.out.println("The data does not exist");
        else
        {
        System.out.println("Input Bill Date         : ");
        billDate[foundIndex] = input.next();
        
        System.out.println("Input Owner Name        : ");
        ownerName[foundIndex] = input.next() + input.nextLine();
        
        System.out.println("Input Owner Address     : ");
        ownerAddress[foundIndex] = input.next() + input.nextLine();
        
        System.out.println("Input arrears           : ");
        arrears[foundIndex] = input.nextDouble();
        
        System.out.println("Input Previous Reading  : ");
        previousRead[foundIndex] = input.nextInt();
        
        System.out.println("Input Current Reading   : ");
        currentRead[foundIndex] = input.nextInt();
        
        totalUnit[foundIndex] = currentRead[foundIndex]-previousRead[foundIndex];
         currentCharge[foundIndex] = calculateCurrentCharge(foundIndex, totalUnit);
         totalBill[foundIndex] = arrears[foundIndex] + currentCharge[foundIndex];
         
                    
        System.out.println("The total unit, current charge and total bill has been calculated successfully");
        }
    }
      
    public static void deleteData(int foundIndex,int bilOwner, String[]accNum,String[]billDate,String[]ownerName,
            String[]ownerAddress,double[]arrears,int[]previousRead,int[]currentRead,int[]totalUnit,
            double[]currentCharge,double[]totalBill)  // method delete data (call in main case 5:delete)
    {
        if(foundIndex == -1)
            System.out.println("The data does not exist");
        else
        {

            accNum[foundIndex] = null;
            billDate[foundIndex] = null;
            ownerName[foundIndex] = null;
            ownerAddress[foundIndex] = null;
            arrears[foundIndex] = 0.00;
            previousRead[foundIndex] = 0;
            currentRead[foundIndex] = 0;
            totalUnit[foundIndex] = 0;
            currentCharge[foundIndex] = 0.00;
            totalBill[foundIndex] = 0.00;
            
            System.out.println("The owner data has been deleted");
        }
    } 
    
}//ElectricityBill
