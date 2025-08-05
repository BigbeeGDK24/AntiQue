/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DTO;

import java.util.Scanner;

/**
 *
 * @author ASUS
 */
public class Painting extends Item{
    private int height;
    private int width;
    private boolean isWatercolour;
    private boolean isFramed;

    public Painting() {
    }

    public Painting(int value, String creator,int height, int width, boolean isWatercolour, boolean isFramed) {
        super(value, creator);
        this.height = height;
        this.width = width;
        this.isWatercolour = isWatercolour;
        this.isFramed = isFramed;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public int getWidth() {
        return width;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public boolean isWatercolour() {
        return isWatercolour;
    }

    public void setisWatercolour(boolean isWatercolour) {
        this.isWatercolour = isWatercolour;
    }

    public boolean isFramed() {
        return isFramed;
    }

    public void setisFramed(boolean isFramed) {
        this.isFramed = isFramed;
    }
    public void inputPainting(){
         super.input();
        Scanner adu = new Scanner(System.in);
        System.out.print("Input height: ");
        height = adu.nextInt();
        System.out.print("Input width: ");
        width = adu.nextInt();
        System.out.print("Is watercolour (true/false): ");
        isWatercolour = adu.nextBoolean();
        System.out.print("Is framed (true/false): ");
        isFramed = adu.nextBoolean();
        
    }
    public void outputPainting(){
      super.output();
      System.out.println("Height: " + height);
      System.out.println("Width: " + width);
      System.out.println("Watercolour: " + isWatercolour);
      System.out.println("Framed: " + isFramed);
    }
    
}
