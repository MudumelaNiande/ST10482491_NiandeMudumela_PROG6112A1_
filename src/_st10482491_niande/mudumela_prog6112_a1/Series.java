/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package _st10482491_niande.mudumela_prog6112_a1;

/**
 *
 * @author niand
 */
import java.util.ArrayList;

public class Series {
    public String seriesID;
    public String seriesName;
    public String seriesAge;
    public String seriesNumberOfEpisodes;
    public static ArrayList<Series> seriesModels = new ArrayList<>();
    
    public Series(){
        
    }
    
    public Series(String seriesID, String seriesName, String seriesAge, String seriesNumberOfEpisodes){
        this.seriesID = seriesID;
        this.seriesName = seriesName;
        this.seriesAge = seriesAge;
        this.seriesNumberOfEpisodes = seriesNumberOfEpisodes;
    }
    
    public static void captureSeries(String seriesID, String seriesName, String seriesAge, String seriesNumberOfEpisodes){
        Series series = new Series(seriesID, seriesName, seriesAge, seriesNumberOfEpisodes);
        seriesModels.add(series);
    }
    
    public static String searchSeries(String seriesID){
        String output = "";
        boolean found = false;
        for(int i = 0; i < seriesModels.size(); i++){
            if(seriesID.equals(seriesModels.get(i).seriesID)){
                found = true;
                output += "Series ID: " + seriesID + "\n"
                    + "Series Name: " + seriesModels.get(i).seriesName + "\n"
                    + "Series Age Restriction: " + seriesModels.get(i).seriesAge + "\n"
                    + "Series Number of Episodes: " + seriesModels.get(i).seriesNumberOfEpisodes + "\n"
                    + "-----------------------------------------\n";
            }
        }
        
        if(!found){
            output = "Series with Series ID: " + seriesID + " was not found!\n"
                    + "-----------------------------------------\n";
        }
        return output;
    }
    
    public static void updateSeries(String seriesID, String seriesName, String seriesAge, String seriesNumberOfEpisodes){
        for(int i = 0; i < seriesModels.size(); i++){
            if(seriesID.equals(seriesModels.get(i).seriesID)){
                seriesModels.get(i).seriesName = seriesName;
                seriesModels.get(i).seriesAge = seriesAge;
                seriesModels.get(i).seriesNumberOfEpisodes = seriesNumberOfEpisodes;
            }
        }
    }
    
    public static void deleteSeries(String seriesID){
        for(int i = 0; i < seriesModels.size(); i++){
            if(seriesID.equals(seriesModels.get(i).seriesID)){
                seriesModels.remove(i);
            }
        }
    }
    
    public static void seriesReport(){
        for(int i = 0; i < seriesModels.size(); i++){
            System.out.println("Series " + (i+1));
            System.out.println("-----------------------------------------");
            System.out.println("Series ID: " + seriesModels.get(i).seriesID);
            System.out.println("Series Name: " + seriesModels.get(i).seriesName);
            System.out.println("Series Age Restriction: " + seriesModels.get(i).seriesAge);
            System.out.println("Number of Episodes: " + seriesModels.get(i).seriesNumberOfEpisodes);
            System.out.println("-----------------------------------------");
        }
    }
    
    public static void exitSeriesApplication(boolean running){
        if(!running){
            System.out.println("Goodbye!");
        }
    }
    
    public static boolean checkAge(String age){
        boolean valid;
        if(!((age.equals("2") || age.equals("3") || age.equals("4") || age.equals("5") || age.equals("6") ||
        age.equals("7") || age.equals("8") || age.equals("9") || age.equals("10") || age.equals("11") ||
        age.equals("12") || age.equals("13") || age.equals("14") || age.equals("15") || age.equals("16") ||
        age.equals("17") || age.equals("18")))){
            valid = false;
        }
        else{
            valid = true;
        }
        
        return valid;
    }
    
    public String getSeriesID(){
        return seriesID;
    }
    
}
