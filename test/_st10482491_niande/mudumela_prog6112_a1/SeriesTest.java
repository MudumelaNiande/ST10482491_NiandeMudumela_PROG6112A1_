/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package _st10482491_niande.mudumela_prog6112_a1;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author niand
 */
public class SeriesTest {
    String seriesID = "101";
    String seriesName = "Extreme Sports";
    String seriesAge = "12";
    String seriesNumberOfEpisodes = "10";

    @Test
    public void testSearchSeries() {
        Series series = new Series(seriesID, seriesName, seriesAge, seriesNumberOfEpisodes);
        series.captureSeries(seriesID, seriesName, seriesAge, seriesNumberOfEpisodes);
        String actual = Series.searchSeries(series.seriesID);
        String expected = "Series ID: " + seriesID + "\n"
                + "Series Name: " + seriesName + "\n"
                + "Series Age Restriction: " + seriesAge + "\n"
                + "Series Number of Episodes: " + seriesNumberOfEpisodes + "\n"
                + "-----------------------------------------\n";
        System.out.println(expected);
        System.out.println(actual);
        assertEquals(expected, actual);
    }
    
    @Test
    public void searchSeries_SeriesNotFound(){
        Series series = new Series(seriesID, seriesName, seriesAge, seriesNumberOfEpisodes);
        series.captureSeries(seriesID, seriesName, seriesAge, seriesNumberOfEpisodes);
        String actual = Series.searchSeries("102");
        String expected = "Series with Series ID: 102 was not found!\n"
                    + "-----------------------------------------\n";
        System.out.println(expected);
        System.out.println(actual);
        assertEquals(expected, actual);
    }
    
    @Test
    public void testUpdateSeries() {
        Series series = new Series(seriesID, seriesName, seriesAge, seriesNumberOfEpisodes);
        series.captureSeries(seriesID, seriesName, seriesAge, seriesNumberOfEpisodes);
        series.updateSeries(seriesID, "Extreme Sports 2025", seriesAge, seriesNumberOfEpisodes);
        boolean check;
        if(Series.seriesModels.get(0).seriesName.equals("Extreme Sports 2025")){
            check = true;
        }
        else{
            check = false;
        }
        assertTrue(check);
    }

    @Test
    public void testDeleteSeries() {
        Series series = new Series(seriesID, seriesName, seriesAge, seriesNumberOfEpisodes);
        series.captureSeries(seriesID, seriesName, seriesAge, seriesNumberOfEpisodes);
        series.deleteSeries(seriesID);
        boolean check;
        if(Series.seriesModels.isEmpty()){
            check = true;
        }
        else{
            check = false;
        }
        assertTrue(check);
    }
    
    @Test
    public void deleteSeries_SeriesNotFound(){
        Series series = new Series(seriesID, seriesName, seriesAge, seriesNumberOfEpisodes);
        series.captureSeries(seriesID, seriesName, seriesAge, seriesNumberOfEpisodes);
        boolean check;
        if(!Series.seriesModels.isEmpty()){
            check = true;
        }
        else{
            check = false;
        }
        assertTrue(check);
    }
    
    @Test
    public void testSeriesAgeRestriction_AgeValid(){
        Series series = new Series(seriesID, seriesName, seriesAge, seriesNumberOfEpisodes);
        series.captureSeries(seriesID, seriesName, seriesAge, seriesNumberOfEpisodes);
        boolean check;
        if(Series.checkAge(seriesAge)){
            check = true;
        }
        else{
            check = false;
        }
        assertTrue(check);
    }
    
    @Test
    public void testSeriesAgeRestriction_AgeInvalid(){
        Series series = new Series(seriesID, seriesName, seriesAge, seriesNumberOfEpisodes);
        series.captureSeries(seriesID, seriesName, seriesAge, seriesNumberOfEpisodes);
        boolean check;
        if(!Series.checkAge("90")){
            check = true;
        }
        else{
            check = false;
        }
        assertTrue(check);
    }
    
}
