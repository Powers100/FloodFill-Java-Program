/**
 * FloodFill.java
 * Programming Assignment 2
 * Author: Donovan Powers
 * Description:
 *   Implements a recursive flood fill algorithm that reads a 2D grid from a file,
 *   fills a region starting from a user-specified cell, and writes the result back to a file.
 */

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.util.Scanner;

public class FloodFill {
    // reads data from the file, builds and returns a 2-D char array. It returns null if an exception is raised.
    public char[][] build2DArray(String filename){
        try (Scanner scnr = new Scanner(new FileInputStream(filename))) {
            int rows = scnr.nextInt(); // N
            int cols = scnr.nextInt(); // M
            scnr.nextLine(); // move to the next line

            char[][] fileArray = new char[rows][cols]; // create a char array to store the chars into their respective index

            // for each row and each col insert the chars from the file into their index in the char array
            for (int i = 0; i < rows && scnr.hasNextLine(); i++) {
                String line = scnr.nextLine();
                for (int j = 0; j < cols && j < line.length(); j++) {
                    fileArray[i][j] = line.charAt(j);
                }
            }

            return fileArray;
        }
        catch (FileNotFoundException e) {
            return null;
        }
        catch (Exception e) {
            return null;
        }
    }

    // The parameters of row and col represent the start cell position. This method replaces the start cell character 
    // with “replacement” character, then recurs up, down, left, and right, (NOT diagonally) and replaces similar 
    // character with the “replacement” character.
    private char targetChar;
    public void fill(char[][] arr, int row, int col, char replacement){
        // Check that row and col are not out of bounds
        if (row < 0 || row >= arr.length || col < 0 || col >= arr[row].length) {
            return;
        }

        // set targetChar only on the first call
        if (targetChar == '\0') {
            targetChar = arr[row][col];
        }

        // No need to fill if the char is already the replacement
        if (targetChar == replacement) {
                return;
        }

        // If this cell doesn't match the char being removed stop
        if (arr[row][col] != targetChar) {
            return;
        }

        // Replace character
        arr[row][col] = replacement;

        // Recursive calls: up, down, left, right
        fill(arr, row - 1, col, replacement); // up
        fill(arr, row + 1, col, replacement); // down
        fill(arr, row, col - 1, replacement); // left
        fill(arr, row, col + 1, replacement); // right
    }

    // Saves the 2-D array to the file (specified as the filename). The first line should be two numbers: N and M, 
    // where N is the number of rows of the 2-D arr, and M is the number of elements in each row. It is followed by 
    // N lines and each line represents the characters in each row. Please refer to the data file for the format requirement.
    public void save(char[][] arr, String filename){
        try (PrintWriter outFS = new PrintWriter(new FileOutputStream(filename))) {
            int numRows = arr.length;
            int numCols = arr[0].length;

            // Write the dimensions to file
            outFS.println(numRows + " " + numCols);

            // Write array contents to the file
            for (int i = 0; i < numRows; i++) {
                for (int j = 0; j < numCols; j++) {
                    outFS.print(arr[i][j]);
                }
                outFS.println();
            }
        }
        catch (Exception e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }

    // prints the 2-D char array in the correct format
    public void print(char[][] arr){
        int numRows = arr.length;
        int numCols = arr[0].length;

        System.out.println(numRows + " " + numCols);

        for (int i = 0; i < numRows; i++) {
            for (int j = 0; j < numCols; j++) {
                System.out.print(arr[i][j]);
            }
            System.out.println();
        }
   }

   public static void main(String[] args) {
        FloodFill ff = new FloodFill();

        // Load the file
        char[][] grid = ff.build2DArray("data1.txt");

        if (grid == null) {
            System.out.println("Failed to load data from file.");
            return;
        }

        System.out.println("Original Grid:");
        ff.print(grid);

        // Perform fill operation
        ff.fill(grid, 1, 2, '*');

        System.out.println("\nGrid After Fill:");
        ff.print(grid);

        ff.save(grid, "filledData.txt");
   }
}
