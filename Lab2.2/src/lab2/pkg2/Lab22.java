/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab2.pkg2;

import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author boerd
 */
public class Lab22 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of floors: ");
        int floors = sc.nextInt();

        System.out.print("Enter number of rooms per floor: ");
        int roomsPerFloor = sc.nextInt();

        boolean[][] rooms = new boolean[floors][roomsPerFloor];
        initRooms(rooms);

        int choice = 0;
        while (choice != 7) {
            System.out.println("1) Display hotel");
            System.out.println("2) Book a room");
            System.out.println("3) Find first free room in range");
            System.out.println("4) Free a room");
            System.out.println("5) Find three consecutive free rooms");
            System.out.println("6) Show occupied count");
            System.out.print("Choice: ");
            choice = sc.nextInt();

            if (choice == 1) {
                print(rooms);
            }else if (choice == 2) {
                System.out.print("Floor: ");
                int f = sc.nextInt() - 1;
                System.out.print("Room: ");
                int r = sc.nextInt() - 1;
                bookARoom(rooms,f,r);
            }else if (choice == 3) {
                System.out.print("Start floor: ");
                int s = sc.nextInt() - 1;
                System.out.print("End floor: ");
                int e = sc.nextInt() - 1;
                firstFree(rooms, s, e);
            }else if (choice == 4){
                System.out.print("Floor: ");
                int f = sc.nextInt() - 1;
                System.out.print("Room: ");
                int r = sc.nextInt() - 1;
                freeARoom(rooms, f, r);
            }else if (choice ==5){
                findThree(rooms);
            }else if (choice == 6){
                occupiedCount(rooms);
            }
        }
    }
    
   
    
    public static void initRooms(boolean[][] rooms){
        Random rand = new Random();
        for(int i=0; i<rooms.length;i++){
            for (int j = 0; j < rooms[i].length; j++) {
                rooms[i][j] = rand.nextBoolean();
        }
    }
}
    
public static void print(boolean[][] rooms){
    for(int i=0;i<rooms.length;i++){
        System.out.print("Floor " + (i + 1) + ": ");
            for (int j = 0; j < rooms[i].length; j++) {
                if (rooms[i][j]) {
                    System.out.print("X ");
                } else {
                    System.out.print("O ");
                }
            }
            System.out.println();
        }
    }

public static void bookARoom(boolean[][] rooms, int floor, int room) {
        if (rooms[floor][room]) {
            System.out.println("Room is occupied");
        } else {
            rooms[floor][room] = true;
            System.out.println("Room booked");
        }
    }

public static void freeARoom(boolean[][] rooms, int floor, int room){
    if(rooms[floor][room]){
        rooms[floor][room] = false;
        System.out.println("Room is free");
    }else{
        System.out.println("Room is already free!");
    }
}

public static void firstFree(boolean[][] rooms, int startFloor, int endFloor) {
    boolean found = false;
    for (int i = startFloor; i <= endFloor && !found; i++) {
            for (int j = 0; j < rooms[i].length && !found; j++) {
                if (!rooms[i][j]) {
                    System.out.println("First free: Floor " + (i + 1) + " Room " + (j + 1));
                    found = true;
                }
            }
    }
    if (!found) {
            System.out.println("No free room found!");
    }
}

public static void occupiedCount(boolean[][] rooms){
    int count=0;
    for(int i=0; i<rooms.length; i++){
        for(int j = 0; j < rooms[i].length; j++){
            if(rooms[i][j]){
                count++;
            }
        }
    }
    System.out.println("Total occupied: " + count);
}

public static void findThree(boolean[][]rooms){
    boolean found = false;
        for (int i = 0; i < rooms.length && !found; i++) {
            for (int j = 0; j <= rooms[i].length - 3 && !found; j++) {
                if (!rooms[i][j] && !rooms[i][j+1] && !rooms[i][j+2]) {
                    System.out.println("Three free rooms: Floor " + (i+1) + " Rooms " + (j+1) + ", " + (j+2) + ", " + (j+3));
                    found = true;
                }
            }
        }
        if (!found) {
            System.out.println("No three consecutive free rooms");
        }
}




}
