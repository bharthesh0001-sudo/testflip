package org.example;
import java.util.ArrayList;
public class zomatorder {
    public static void main(String[] args) {



                ArrayList<FoodIteam> menu = new ArrayList<>();


                menu.add(new FoodIteam(1, "Pizza", 200));
                menu.add(new FoodIteam(2, "Burger", 100));
                menu.add(new FoodIteam(3, "Biryani", 180));


                System.out.println("MENU:");
                for (FoodIteam f : menu) {
                    System.out.println(f.id + " " + f.name + " ₹" + f.price);
                }


                for (FoodIteam f : menu) {
                    if (f.id == 1) {
                        f.isOrdered = true;
                        System.out.println("\nOrdered: " + f.name);
                    }
                }

                for (FoodIteam f : menu) {
                    if (f.id == 1) {
                        f.isOrdered = false;
                        System.out.println("Cancelled: " + f.name);
                    }
                }
                System.out.println("\nFINAL STATUS:");
                for (FoodIteam f : menu) {
                    System.out.println(f.name + " Ordered? " + f.isOrdered);
                }
            }
        }



