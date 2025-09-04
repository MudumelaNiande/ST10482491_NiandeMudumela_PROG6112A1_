/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package _st10482491_niande.mudumela_prog6112_a1;

/**
 *
 * @author niand
 */
import java.util.Scanner;
public class ST10482491_PROG6112A1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        String choice;   
        String seriesID;
        String seriesName;
        String seriesAge;
        String seriesNumEp;
        boolean running = true;
        
        
        Scanner scanner = new Scanner(System.in);
        Series series = new Series();
        
        System.out.println("LATEST SERIES - 2025");
        System.out.println("************************************");
        System.out.println("Enter 1 to launch menu or any other key to exit");
        choice = scanner.nextLine();
                
        if(!choice.equals("1")){
            running = false;
            Series.exitSeriesApplication(running);
        }
            
        while(running){         
            System.out.println("Please select one of the following menu items:");
            System.out.println("(1) Capture a new series");
            System.out.println("(2) Search for a series");
            System.out.println("(3) Update series age restriction");
            System.out.println("(4) Delete a series series");
            System.out.println("(5) Print series report - 2025");
            System.out.println("(6) Exit application");
            choice = scanner.nextLine();
            
            if(choice.equals("1")){
                System.out.println("CAPTURE A NEW SERIES");
                System.out.println("***************************");
                
                System.out.print("Enter the series ID: ");
                seriesID = scanner.nextLine();
                
                System.out.print("Enter the series name: ");
                seriesName = scanner.nextLine();
                
                System.out.print("Enter the series age restriction: ");
                seriesAge = scanner.nextLine();
                boolean valid = Series.checkAge(seriesAge);
                    while(!valid){
                        System.out.println("You have entered an incorret series age!!!");
                        System.out.print("Please re-enter the series age: ");
                        seriesAge = scanner.nextLine();
                        valid = Series.checkAge(seriesAge);
                    }                
                
                System.out.print("Enter the number of episodes for " + seriesName + ": ");
                seriesNumEp = scanner.nextLine();
                
                Series.captureSeries(seriesID, seriesName, seriesAge, seriesNumEp);
                System.out.println("Series processed succssfully!!!");
                
            
                System.out.println("Enter (1) to launch the menu or any other key to exit");
                choice = scanner.nextLine();
            
                if(!choice.equals("1")){
                    running = false;
                    Series.exitSeriesApplication(running);
                }
            }
            else if(choice.equals("2")){
                System.out.print("Enter the series id to search: ");
                seriesID = scanner.nextLine();
                System.out.println("-----------------------------------------");
                System.out.print(Series.searchSeries(seriesID));
                System.out.println("Enter (1) to launch menu or any other key to exit");
                choice = scanner.nextLine();
                
                if(!choice.equals("1")){
                    running = false;
                    Series.exitSeriesApplication(running);
                }
            }
            else if(choice.equals("3")){
                System.out.print("Enter the series ID to update: ");
                seriesID = scanner.nextLine();
                
                System.out.print("Enter the series name: ");
                seriesName = scanner.nextLine();
                
                System.out.print("Enter the the series age restriction: ");
                seriesAge = scanner.nextLine();
                
                System.out.print("Enter the number of episodes: ");
                seriesNumEp = scanner.nextLine();
                
                Series.updateSeries(seriesID, seriesName, seriesAge, seriesNumEp);
                
                System.out.println("Enter (1) to launch menu or any other key to exit");
                choice = scanner.nextLine();
                if(!choice.equals("1")){
                    running = false;
                    Series.exitSeriesApplication(running);
                }
            }
            else if(choice.equals("4")){
                System.out.print("Enter the series ID to delete: ");
                seriesID = scanner.nextLine();
                
                System.out.println("Are you sure you want to delete series " + seriesID + " from the system? Yes (y) to delete.");
                choice = scanner.nextLine();
                
                if(choice.equals("y")){
                    Series.deleteSeries(seriesID);
                    System.out.println("-----------------------------------------");
                    System.out.println("Series with series ID " + seriesID + " WAS deleted!");
                    System.out.println("-----------------------------------------");
                }
                
                System.out.println("Enter (1) to launch menu or any other key to exit");
                choice = scanner.nextLine();
                if(!choice.equals("1")){
                    running = false;
                    Series.exitSeriesApplication(running);
                }
            }
            else if(choice.equals("5")){
                Series.seriesReport();
                
                System.out.println("Enter (1) to launch menu or any other key to exit");
                choice = scanner.nextLine();
                if(!choice.equals("1")){
                    running = false;
                    Series.exitSeriesApplication(running);
                }
            }
            else if(choice.equals("6")){
                running = false;
                Series.exitSeriesApplication(running);
                //second commit
            }
        }
        
        
    }
    
}
